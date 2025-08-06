package com.van.domain.activity.service.trial;

import com.van.domain.activity.model.entity.MarketProductEntity;
import com.van.domain.activity.model.entity.TrialBalanceEntity;
import com.van.domain.activity.service.trial.factory.DefaultActivityStrategyFactory;
import com.van.types.design.framework.tree.StrategyHandler;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
// 首页营销服务
@Service
public class IndexGroupBuyMarketService implements IIndexGroupBuyMarketService {
    @Resource
    private DefaultActivityStrategyFactory strategyFactory;

    @Override
    public TrialBalanceEntity indexMarketTrial(MarketProductEntity marketProductEntity) throws Exception {
        // 获取责任链入口处理器
        StrategyHandler<MarketProductEntity, DefaultActivityStrategyFactory.DynamicContext, TrialBalanceEntity> chain = strategyFactory.getStrategyChainEntrance();
        // 创建上下文对象，用于在责任链节点间传递数据
        DefaultActivityStrategyFactory.DynamicContext context = new DefaultActivityStrategyFactory.DynamicContext();
        // 执行责任链处理流程
        TrialBalanceEntity result = chain.apply(marketProductEntity, context);

        return result;
    }
}
