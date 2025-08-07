package com.van.domain.activity.service.discount;

import com.van.domain.activity.model.valobj.GroupBuyActivityDiscountVO;

import java.math.BigDecimal;

public interface IDiscountCalculateService {

    // 定义折扣计算的接口，包括用户ID、商品原始价格、折扣计划配置。
    BigDecimal calculate(String userId, BigDecimal originalPrice, GroupBuyActivityDiscountVO.GroupBuyDiscount groupBuyDiscount);

}
