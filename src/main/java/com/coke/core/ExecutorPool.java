package com.coke.core;


import com.coke.base.AbstractExe;
import com.coke.entity.DyCodeConfig;
import com.coke.gateway.DyCodeConfigGateway;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author wuq
 * @version 1.0.0
 * @class ExecutorPool.java
 * @department R&D Center
 * @date 2025/11/20 09:44
 * @desc
 */
@Component
public class ExecutorPool {

    @Resource
    private ApplicationContext ioc;

    @Resource
    private DyCodeConfigGateway dyCodeConfigGateway;

    /**
     * 获取适配器
     *
     * @param name adapterName
     * @return Adapter
     */
    public AbstractExe get(String name) {
        if (ioc.containsBean(name)) {
            return (AbstractExe) ioc.getBean(name);
        }
        // 数据库获取源码
        DyCodeConfig byConfigKey = dyCodeConfigGateway.findByConfigKey(name);
        if (null == byConfigKey) {
            throw new RuntimeException("未找到对应的适配器");
        }
        // TODO
        try {
            return getOrCreateEngine(name, byConfigKey.getConfigVal());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // 缓存：ruleName -> RuleEngine 实例
    private final ConcurrentHashMap<String, AbstractExe> ENGINE_CACHE = new ConcurrentHashMap<>();

    //     缓存：ruleName -> 最后更新时间戳（用于检测变更）
    private final ConcurrentHashMap<String, Long> LAST_MODIFIED_CACHE = new ConcurrentHashMap<>();

    private AbstractExe getOrCreateEngine(String ruleName, String currentCode) throws Exception {
        // 1. 获取当前代码 & 时间戳（模拟 DB 更新时间）
        if (currentCode == null) {
            throw new IllegalArgumentException("Rule not found: " + ruleName);
        }
        // 2. 检查是否需要重新编译（简单按代码内容哈希判断）
        long codeHash = currentCode.hashCode();
        Long cachedHash = LAST_MODIFIED_CACHE.get(ruleName);
        if (cachedHash == null || cachedHash != codeHash) {
            // 重新编译
            Class<?> clazz = InMemoryCompiler.compile(ruleName, currentCode, ExecutorPool.class.getClassLoader());
            AbstractExe instance = (AbstractExe) clazz.newInstance();
            ENGINE_CACHE.put(ruleName, instance);
            LAST_MODIFIED_CACHE.put(ruleName, codeHash);
            // 用代码哈希作为版本标识
        }
        return ENGINE_CACHE.get(ruleName);
//        return instance;
    }
}
