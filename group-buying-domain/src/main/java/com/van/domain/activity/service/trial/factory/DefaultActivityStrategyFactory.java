package com.van.domain.activity.service.trial.factory;

import com.van.domain.activity.model.entity.MarketProductEntity;
import com.van.domain.activity.model.entity.TrialBalanceEntity;
import com.van.domain.activity.model.valobj.GroupBuyActivityDiscountVO;
import com.van.domain.activity.model.valobj.SkuVO;
import com.van.domain.activity.service.trial.node.RootNode;
import com.van.types.design.framework.tree.StrategyHandler;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;

/**
 * 活动策略工厂
 */
@Service
public class DefaultActivityStrategyFactory {

//    private final RootNode rootNode;
//
//    public DefaultActivityStrategyFactory(RootNode rootNode) {
//        this.rootNode = rootNode;
//    }
    @Resource
    private RootNode rootNode;

    /**
     * 获取责任链入口处理器
     * @return 返回责任链的根节点，作为策略处理器
     */
    public StrategyHandler<MarketProductEntity, DynamicContext, TrialBalanceEntity> getStrategyChainEntrance() {
        return rootNode;
    }

    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class DynamicContext {
        // 拼团活动营销配置值对象
        private GroupBuyActivityDiscountVO groupBuyActivityDiscountVO;
        // 商品信息
        private SkuVO skuVO;
        // 折扣金额
        private BigDecimal deductionPrice;
        // 支付金额
        private BigDecimal payPrice;
        // 活动可见性限制
        private boolean visible;
        // 活动可参与限制
        private boolean enable;
    }
}
