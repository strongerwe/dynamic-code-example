package com.coke.base;


import com.coke.base.request.ApiRequest;
import com.coke.base.response.ApiResponse;

/**
 * @author wuq
 * @version 1.0.0
 * @class Resolver.java
 * @department R&D Center
 * @date 2025/11/19 17:36
 * @desc
 */
public interface Resolver {

    ApiResponse resolve(ApiRequest request);
}
