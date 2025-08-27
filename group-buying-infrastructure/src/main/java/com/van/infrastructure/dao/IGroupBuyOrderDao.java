package com.van.infrastructure.dao;

import com.van.infrastructure.dao.po.GroupBuyOrderPO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface IGroupBuyOrderDao {

    void insert(GroupBuyOrderPO groupBuyOrder);

    int updateAddLockCount(String teamId);

    int updateSubtractionLockCount(String teamId);

    GroupBuyOrderPO queryGroupBuyProgress(String teamId);

    GroupBuyOrderPO queryGroupBuyTeamByTeamId(String teamId);

    int updateAddCompleteCount(String teamId);

    int updateOrderStatus2COMPLETE(String teamId);


}
