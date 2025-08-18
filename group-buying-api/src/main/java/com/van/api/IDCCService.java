package com.van.api;

import com.van.api.response.Response;

// DCC 动态配置中心
public interface IDCCService {

    Response<Boolean> updateConfig(String key, String value);

}
