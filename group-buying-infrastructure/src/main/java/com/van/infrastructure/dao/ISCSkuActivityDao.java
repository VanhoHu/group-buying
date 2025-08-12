package com.van.infrastructure.dao;

import com.van.infrastructure.dao.po.SCSkuActivityPO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ISCSkuActivityDao {

    SCSkuActivityPO querySCSkuActivityBySCGoodsId(SCSkuActivityPO scSkuActivity);
}
