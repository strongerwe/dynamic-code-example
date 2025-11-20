package com.coke.core.exe;


import com.alibaba.fastjson2.JSONObject;
import com.coke.base.AbstractExe;
import com.coke.base.request.ApiRequest;
import com.coke.base.response.ApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * @author wuq
 * @version 1.0.0
 * @class CustomAExe.java
 * @department R&D Center
 * @date 2025/11/20 09:26
 * @desc
 */
@Slf4j
@Component(value = "CustomAExe")
public class CustomAExe extends AbstractExe {

    @Override
    public ApiResponse execute(ApiRequest apiRequest) throws Throwable {
        log.info("CustomAExe.execute|{}", JSONObject.toJSONString(apiRequest));
        return new ApiResponse().setId(1L).setName("wuq").setOutput("wuq");
    }
}
