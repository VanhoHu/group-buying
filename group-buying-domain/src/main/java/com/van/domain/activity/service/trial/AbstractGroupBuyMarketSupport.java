package com.van.domain.activity.service.trial;

import com.van.domain.activity.adapter.repository.IActivityRepository;
import com.van.domain.activity.model.entity.MarketProductEntity;
import com.van.domain.activity.model.entity.TrialBalanceEntity;
import com.van.domain.activity.service.trial.factory.DefaultActivityStrategyFactory;
import com.van.types.design.framework.tree.AbstractMultiThreadStrategyRouter;
import com.van.types.design.framework.tree.AbstractStrategyRouter;

import javax.annotation.Resource;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

// 抽象的拼团营销支撑类
public abstract class AbstractGroupBuyMarketSupport <MarketProductEntity, DynamicContext, TrialBalanceEntity> extends
        AbstractMultiThreadStrategyRouter<com.van.domain.activity.model.entity.MarketProductEntity,
                        DefaultActivityStrategyFactory.DynamicContext,
                        com.van.domain.activity.model.entity.TrialBalanceEntity>
{

    protected long timeout = 500;

    @Resource
    protected IActivityRepository repository;

    @Override
    protected void multiThread(com.van.domain.activity.model.entity.MarketProductEntity requestParameter, DefaultActivityStrategyFactory.DynamicContext dynamicContext) throws ExecutionException, InterruptedException, TimeoutException {
        // 缺省的方法
    }
}
