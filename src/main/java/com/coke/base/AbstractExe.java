package com.coke.base;


import com.coke.base.request.ApiRequest;
import com.coke.base.response.ApiResponse;

/**
 * @author wuq
 * @version 1.0.0
 * @class AbstractExe.java
 * @department R&D Center
 * @date 2025/11/19 17:37
 * @desc
 */
public abstract class AbstractExe implements Exe<ApiRequest, ApiResponse> {

    @Override
    public ApiResponse execute(ApiRequest apiRequest) throws Throwable {
        return null;
    }

}
