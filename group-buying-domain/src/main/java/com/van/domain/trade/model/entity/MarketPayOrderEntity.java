package com.van.domain.trade.model.entity;

import com.van.domain.trade.model.valobj.TradeOrderStatusEnumVO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

// 拼团，预购订单营销实体对象
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MarketPayOrderEntity {

    private String orderId;

    /** 拼单组队ID */
    private String teamId;

    private BigDecimal deductionPrice;

    private TradeOrderStatusEnumVO tradeOrderStatusEnumVO;

}
