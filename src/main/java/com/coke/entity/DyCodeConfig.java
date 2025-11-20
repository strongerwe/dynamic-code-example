package com.coke.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 动态编码配置类
 * </p>
 *
 * @author wuq
 * @since 2025-11-17
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("dy_code_config")
public class DyCodeConfig implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "ID", type = IdType.AUTO)
    private Long id;

    /**
     * 应用ID
     */
    private String appId;

    /**
     * 配置类型（0.字符串，1.json）
     */
    private Byte configType;

    /**
     * 配置KEY
     */
    private String configKey;

    /**
     * 编码类名
     */
    private String codeName;

    /**
     * 配置VAL
     */
    private String configVal;

    /**
     * 配置VAL
     */
    private String configValExt;

    /**
     * 配置VAL
     */
    private String configValExt1;

    /**
     * 配置VAL
     */
    private String configValExt2;

    /**
     * 配置VAL
     */
    private String configValExt3;

    /**
     * 是否启用
     */
    private Boolean enabled;

    /**
     * 备注说明
     */
    private String remark;

    /**
     * 创建人
     */
    private String createdBy;

    /**
     * 创建时间
     */
    private LocalDateTime createdTime;

    /**
     * 最后更新人
     */
    private String lastUpdatedBy;

    /**
     * 最后更新时间
     */
    private LocalDateTime lastUpdatedTime;

    /**
     * 是否删除
     */
    @TableLogic
    private Boolean deleted;
}
