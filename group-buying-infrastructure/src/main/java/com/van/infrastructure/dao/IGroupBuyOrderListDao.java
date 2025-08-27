package com.van.infrastructure.dao;

import com.van.infrastructure.dao.po.GroupBuyOrderListPO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface IGroupBuyOrderListDao {

    void insert(GroupBuyOrderListPO groupBuyOrderListReq);

    GroupBuyOrderListPO queryUnpaidOrderByOutTradeNo(GroupBuyOrderListPO groupBuyOrderListReq);

    Integer queryOrderCountByActivityId(GroupBuyOrderListPO groupBuyOrderListReq);

    int updateOrderStatus2COMPLETE(GroupBuyOrderListPO groupBuyOrderListReq);

    List<String> queryGroupBuyCompleteOrderOutTradeNoListByTeamId(String teamId);

}
