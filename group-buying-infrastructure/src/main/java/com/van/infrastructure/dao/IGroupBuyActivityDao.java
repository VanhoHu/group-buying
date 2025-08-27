package com.van.infrastructure.dao;


import com.van.infrastructure.dao.po.GroupBuyActivityPO;
import com.van.infrastructure.dao.po.GroupBuyOrderPO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 拼团活动Dao
 */
@Mapper
public interface IGroupBuyActivityDao {

    List<GroupBuyActivityPO> queryGroupBuyActivityList();

    GroupBuyActivityPO queryValidActivity(GroupBuyActivityPO groupBuyActivityReq);

    GroupBuyActivityPO queryValidActivityByActivityId(Long activityId);

    GroupBuyActivityPO queryGroupBuyActivityByActivityId(Long activityId);

}
