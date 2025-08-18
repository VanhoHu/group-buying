package com.van.api;

import com.van.api.dto.LockMarketPayOrderRequestDTO;
import com.van.api.dto.LockMarketPayOrderResponseDTO;
import com.van.api.response.Response;

// 营销交易服务接口
public interface IMarketTradeService {

    Response<LockMarketPayOrderResponseDTO> lockMarketPayOrder(LockMarketPayOrderRequestDTO lockMarketPayOrderRequestDTO);

}
