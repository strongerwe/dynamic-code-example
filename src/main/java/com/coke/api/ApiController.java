package com.coke.api;


import com.coke.base.request.ApiRequest;
import com.coke.base.response.ApiResponse;
import com.coke.core.CmdExeCore;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @author wuq
 * @version 1.0.0
 * @class ApiController.java
 * @department R&D Center
 * @date 2025/11/20 10:06
 * @desc
 */
@RestController
public class ApiController {
    @Resource
    private CmdExeCore core;

    @PostMapping("/api/execute")
    public ApiResponse execute(@RequestBody ApiRequest request) {
        return core.cmdExe(request.getCmd(), request);
    }
}
