package com.van.infrastructure.dao;

import com.van.infrastructure.dao.po.GroupBuyDiscountPO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 折扣配置Dao
 */
@Mapper
public interface IGroupBuyDiscountDao {

    List<GroupBuyDiscountPO> queryGroupBuyDiscountList();

    GroupBuyDiscountPO queryDiscountInfoByDiscountId(String discountId);

}
