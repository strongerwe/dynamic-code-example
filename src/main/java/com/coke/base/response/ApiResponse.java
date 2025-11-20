package com.coke.base.response;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * @author wuq
 * @version 1.0.0
 * @class ApiResponse.java
 * @department R&D Center
 * @date 2025/11/19 17:35
 * @desc
 */
@Data
@Accessors(chain = true)
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponse {
    private String name;
    private String input;
    private Long id;
    private String output;
}
