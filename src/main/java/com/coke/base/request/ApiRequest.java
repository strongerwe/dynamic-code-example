package com.coke.base.request;


import lombok.Data;

/**
 * @author wuq
 * @version 1.0.0
 * @class ApiRequest.java
 * @department R&D Center
 * @date 2025/11/19 17:35
 * @desc
 */
@Data
public class ApiRequest {

    private String cmd;
    private String input;
    private Long id;
}
