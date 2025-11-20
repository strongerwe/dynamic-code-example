package com.coke.gateway;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.coke.entity.DyCodeConfig;
import com.coke.mapper.DyCodeConfigMapper;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 动态编码配置类 服务实现类
 * </p>
 *
 * @author wuq
 * @since 2025-11-17
 */
@Service
public class DyCodeConfigGatewayImpl extends ServiceImpl<DyCodeConfigMapper, DyCodeConfig> implements DyCodeConfigGateway {

    @Override
    public DyCodeConfig findByConfigKey(String configKey) {
        LambdaQueryWrapper<DyCodeConfig> lambda = new QueryWrapper<DyCodeConfig>().lambda();
        lambda.eq(DyCodeConfig::getConfigKey, configKey).last("limit 1");
        return baseMapper.selectOne(lambda);
    }
}
