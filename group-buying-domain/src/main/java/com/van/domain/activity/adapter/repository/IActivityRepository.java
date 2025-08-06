package com.van.domain.activity.adapter.repository;


import com.van.domain.activity.model.valobj.GroupBuyActivityDiscountVO;
import com.van.domain.activity.model.valobj.SkuVO;

public interface IActivityRepository {

    GroupBuyActivityDiscountVO queryGroupBuyActivityDiscountVO(String source, String channel);

    SkuVO querySkuByGoodsId(String goodsId);
}
