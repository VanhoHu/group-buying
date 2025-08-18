package com.van.domain.activity.adapter.repository;


import com.van.domain.activity.model.valobj.GroupBuyActivityDiscountVO;
import com.van.domain.activity.model.valobj.SCSkuActivityVO;
import com.van.domain.activity.model.valobj.SkuVO;

public interface IActivityRepository {

    GroupBuyActivityDiscountVO queryGroupBuyActivityDiscountVO(Long activityId);

    SkuVO querySkuByGoodsId(String goodsId);

    SCSkuActivityVO querySCSkuActivityBySCGoodsId(String source, String channel, String goodsId);

    boolean isUserInTagRange(String userId, String tagId);

    boolean downgradeSwitch();

    boolean cutRange(String userId);

}
