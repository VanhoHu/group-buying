package com.van.infrastructure.dao;

import com.van.infrastructure.dao.po.SkuPO;
import org.apache.ibatis.annotations.Mapper;
/**
 * 商品查询
 */
@Mapper
public interface ISkuDao {

    SkuPO querySkuByGoodsId(String goodsId);

}
