package com.van.domain.activity.service.trial.node;

import com.alibaba.fastjson.JSON;
import com.van.domain.activity.adapter.repository.IActivityRepository;
import com.van.domain.activity.model.entity.MarketProductEntity;
import com.van.domain.activity.model.entity.TrialBalanceEntity;
import com.van.domain.activity.model.valobj.GroupBuyActivityDiscountVO;
import com.van.domain.activity.service.trial.AbstractGroupBuyMarketSupport;
import com.van.domain.activity.service.trial.factory.DefaultActivityStrategyFactory;
import com.van.types.design.framework.tree.StrategyHandler;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Slf4j
@Service
public class TagNode extends AbstractGroupBuyMarketSupport<MarketProductEntity, DefaultActivityStrategyFactory.DynamicContext, TrialBalanceEntity> {

    @Resource
    private EndNode endNode;
    @Resource
    private IActivityRepository activityRepository;

    @Override
    protected TrialBalanceEntity doApply(MarketProductEntity requestParameter, DefaultActivityStrategyFactory.DynamicContext dynamicContext) throws Exception {
        log.info("人群标签过滤节点-TagNode userId:{} requestParameter:{}", requestParameter.getUserId(), JSON.toJSONString(requestParameter));

        // 获取拼团活动配置
        GroupBuyActivityDiscountVO groupBuyActivityDiscountVO = dynamicContext.getGroupBuyActivityDiscountVO();
        String tagId = groupBuyActivityDiscountVO.getTagId();
        boolean visible = groupBuyActivityDiscountVO.isVisible();
        boolean enable = groupBuyActivityDiscountVO.isEnable();

        // 人群标签为空()
        if (StringUtils.isBlank(tagId)) {
            log.info("人群标签过滤节点-TagNode 不存在tagId，所有人可见");
            dynamicContext.setVisible(true);
            dynamicContext.setEnable(true);
            return router(requestParameter, dynamicContext);
        }

        // 存在人群标签。 检查用户是否属于指定标签（tagId）的人群范围
        boolean within = activityRepository.isUserInTagRange(requestParameter.getUserId(), tagId);
        log.info("人群标签过滤节点-TagNode userId:{} 属于活动标签范围:{}; 是否可见、可参与：{},{}", requestParameter.getUserId(),within,visible,enable);
        // 若 within=true，用户属于指定标签
        dynamicContext.setVisible(visible || within);
        dynamicContext.setEnable(enable || within);

        return router(requestParameter, dynamicContext);
    }

    @Override
    public StrategyHandler<MarketProductEntity, DefaultActivityStrategyFactory.DynamicContext, TrialBalanceEntity> get(MarketProductEntity requestParameter, DefaultActivityStrategyFactory.DynamicContext dynamicContext) throws Exception {
        return endNode;
    }
}
