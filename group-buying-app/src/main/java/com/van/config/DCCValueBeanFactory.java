package com.van.config;

import com.van.types.annotations.DCCValue;
import com.van.types.common.Constants;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.redisson.api.RBucket;
import org.redisson.api.RTopic;
import org.redisson.api.RedissonClient;
import org.springframework.aop.framework.AopProxyUtils;
import org.springframework.aop.support.AopUtils;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

/**
 * 基于 Redis 实现动态配置中心
 */
@Slf4j
@Configuration
public class DCCValueBeanFactory implements BeanPostProcessor {

    private static final String BASE_CONFIG_PATH = "group_buy_market_dcc_";

    private final RedissonClient redissonClient;

    // 缓存 Bean 对象，键为 Redis 的配置键，值为对应的 Bean 实例
    private final Map<String, Object> dccObjGroup = new HashMap<>();

    public DCCValueBeanFactory(RedissonClient redissonClient) {
        this.redissonClient = redissonClient;
    }

    // Redis 消息监听器
    @Bean("dccTopic")
    public RTopic testRedisTopicListener(RedissonClient redissonClient) {
        /**
         * 1. Bean 声明与 RTopic 创建
         * 声明 @Bean("dccTopic")：声明 Spring Bean，名称设为 dccTopic
         * redissonClient.getTopic(...)：创建 Redis 主题通道，通道名为 group_buy_market_dcc
         */
        RTopic topic = redissonClient.getTopic("group_buy_market_dcc");
        /**
         * 2. 消息监听器配置
         *    监听 String 类型的消息
         *    charSequence：频道名称（此处固定为 group_buy_market_dcc）
         *    s：实际消息内容（动态配置更新数据）
         */
        topic.addListener(String.class, (charSequence, s) -> {
            //2.1 消息解析与预处理
            String[] split = s.split(Constants.SPLIT);
            String attribute = split[0];
            String key = BASE_CONFIG_PATH + attribute;
            String value = split[1];

            // 2.2 Redis 配置更新，仅当 Redis 中已存在该配置项时才更新
            RBucket<String> bucket = redissonClient.getBucket(key);
            boolean exists = bucket.isExists();
            if (!exists) return;
            bucket.set(value);

            // 2.3 获取关联的 Bean 实例
            Object objBean = dccObjGroup.get(key);
            if (null == objBean) return; // 无关联Bean则退出

            // 2.4 处理代理对象
            Class<?> objBeanClass = objBean.getClass();
            // 检查 objBean 是否是代理对象
            if (AopUtils.isAopProxy(objBean)) {
                // 获取代理对象的原始目标类
                objBeanClass = AopUtils.getTargetClass(objBean);
            }

            try {
                // 2.5 反射更新字段值
                // 1. getDeclaredField 方法用于获取指定类中声明的所有字段，包括私有字段、受保护字段和公共字段。
                // 2. getField 方法用于获取指定类中的公共字段，即只能获取到公共访问修饰符（public）的字段。
                Field field = objBeanClass.getDeclaredField(attribute);
                field.setAccessible(true);
                field.set(objBean, value);
                field.setAccessible(false);

                log.info("DCC 节点监听，动态设置值 {} {}", key, value);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        return topic;
    }


    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {

        /**
         * 1. 处理代理对象
         * 目的：解决 AOP 代理问题。若 Bean 被代理（如 Spring AOP/CGLIB），直接通过bean.getClass()获取的是代理类而非原始类，导致无法正确读取类上的注解。
         * 工具：
         *      AopUtils.isAopProxy(bean)：检测是否为代理对象。
         *      AopUtils.getTargetClass(bean)：获取原始目标类。
         *      AopProxyUtils.getSingletonTarget(bean)：获取原始目标对象（单例）。
         */
        Class<?> targetBeanClass = bean.getClass();
        Object targetBeanObject = bean;
        if (AopUtils.isAopProxy(bean)) {
            targetBeanClass = AopUtils.getTargetClass(bean);
            targetBeanObject = AopProxyUtils.getSingletonTarget(bean);
        }

        /**
         * 2. 遍历字段并过滤注解
         *   通过反射获取目标类的所有字段
         *   检查字段是否被 @DCCValue 注解标记，未标记则跳过。
         */
        Field[] fields = targetBeanClass.getDeclaredFields();
        for (Field field : fields) {
            if (!field.isAnnotationPresent(DCCValue.class)) {
                continue; // 跳过无注解字段
            }
            DCCValue dccValue = field.getAnnotation(DCCValue.class);

            /**
             * 3. 解析注解值
             *      逻辑：
             *      检查值是否为空。
             *      按 : 分割字符串，第一部分为配置键，第二部分为默认值。
             *      将 BASE_CONFIG_PATH（常量前缀）与配置键拼接，形成完整 Redis 键（如 app:config:isSwitch）。
             */
            String value = dccValue.value();
            if (StringUtils.isBlank(value)) {
                throw new RuntimeException(field.getName() + " @DCCValue is not config value config case 「isSwitch/isSwitch:1」");
            }
            String[] splits = value.split(":");
            String key = BASE_CONFIG_PATH.concat(splits[0]);
            String defaultValue = splits.length == 2 ? splits[1] : null;
            String setValue = defaultValue;
            try {
                // 如果为空则抛出异常
                if (StringUtils.isBlank(defaultValue)) {
                    throw new RuntimeException("dcc config error " + key + " is not null - 请配置默认值！");
                }

                /**
                 * 4.从 Redis 加载配置
                 *     Redis 操作，判断配置Key是否存在，不存在则创建，存在则获取最新值
                 */
                RBucket<String> bucket = redissonClient.getBucket(key);
                boolean exists = bucket.isExists();
                if (!exists) {
                    bucket.set(defaultValue);
                } else {
                    setValue = bucket.get();
                }

                /**
                 * 5.反射注入字段值
                 *   通过反射将 setValue 设置到目标对象的字段中
                 *   注意：需临时设置 setAccessible(true) 以修改私有字段。
                 */
                field.setAccessible(true);
                field.set(targetBeanObject, setValue);
                field.setAccessible(false);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
            /**
             * 6. 记录配置键与 Bean 的映射
             * 目的：将配置键与目标 Bean 关联。
             * 后续用途：当 Redis 中的配置变更时，可通过此映射找到关联的 Bean 并动态更新字段值（需额外实现监听逻辑）。
             */
            dccObjGroup.put(key, targetBeanObject);
        }
        return bean;
    }

}
