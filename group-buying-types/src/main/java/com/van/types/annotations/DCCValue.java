package com.van.types.annotations;


import java.lang.annotation.*;

/**
 * @description 注解：标记字段，表示该字段需要从 Redis 动态配置中心注入值
 */
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD})
@Documented
public @interface DCCValue {
    String value() default "";
}
