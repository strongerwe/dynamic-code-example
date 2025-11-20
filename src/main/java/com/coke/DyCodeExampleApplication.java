package com.coke;


import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @author wuq
 * @version 1.0.0
 * @class DyCodeExampleApplication.java
 * @department R&D Center
 * @date 2025/11/19 17:12
 * @desc
 */
@SpringBootApplication
@MapperScan("com.coke.mapper")
public class DyCodeExampleApplication {

    public static void main(String[] args) {
        SpringApplication.run(DyCodeExampleApplication.class, args);
    }
}
