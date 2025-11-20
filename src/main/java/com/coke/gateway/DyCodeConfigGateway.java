package com.coke.gateway;

import com.baomidou.mybatisplus.extension.service.IService;
import com.coke.entity.DyCodeConfig;

/**
 * <p>
 * 动态编码配置类 服务类
 * </p>
 *
 * @author wuq
 * @since 2025-11-17
 */
public interface DyCodeConfigGateway extends IService<DyCodeConfig> {

    DyCodeConfig findByConfigKey(String configKey);
}
