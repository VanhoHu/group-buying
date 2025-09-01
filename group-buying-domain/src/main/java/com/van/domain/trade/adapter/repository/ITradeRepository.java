package com.van.domain.trade.adapter.repository;

import com.van.domain.trade.model.aggregate.GroupBuyOrderAggregate;
import com.van.domain.trade.model.aggregate.GroupBuyTeamSettlementAggregate;
import com.van.domain.trade.model.entity.GroupBuyActivityEntity;
import com.van.domain.trade.model.entity.GroupBuyTeamEntity;
import com.van.domain.trade.model.entity.MarketPayOrderEntity;
import com.van.domain.trade.model.valobj.GroupBuyProgressVO;

//交易仓储服务接口
public interface ITradeRepository {

    MarketPayOrderEntity queryUnpaidMarketPayOrderEntityByOutTradeNo(String userId, String outTradeNo);

    MarketPayOrderEntity lockMarketPayOrder(GroupBuyOrderAggregate groupBuyOrderAggregate);

    GroupBuyProgressVO queryGroupBuyProgress(String teamId);

    GroupBuyActivityEntity queryGroupBuyActivityEntityByActivityId(Long activityId);

    Integer queryOrderCountByActivityId(Long activityId, String userId);

    GroupBuyTeamEntity queryGroupBuyTeamByTeamId(String teamId);

    void settlementMarketPayOrder(GroupBuyTeamSettlementAggregate groupBuyTeamSettlementAggregate);

    boolean isSCBlackIntercept(String source, String channel);


}
