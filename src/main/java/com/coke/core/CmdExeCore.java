package com.coke.core;


import com.coke.base.request.ApiRequest;
import com.coke.base.response.ApiResponse;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * @author wuq
 * @version 1.0.0
 * @class CmdExeCore.java
 * @department R&D Center
 * @date 2025/11/20 09:30
 * @desc
 */
@Component
public class CmdExeCore {

    @Resource
    private ExecutorPool executorPool;

    public ApiResponse cmdExe(String name, ApiRequest request) {
        try {
            return executorPool.get(name).execute(request);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }
}
