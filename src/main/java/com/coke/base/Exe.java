package com.coke.base;


/**
 * @author wuq
 * @version 1.0.0
 * @class Exe.java
 * @department R&D Center
 * @date 2025/11/19 17:20
 * @desc
 */
public interface Exe<E, R> {
    R execute(E e) throws Throwable;
}
