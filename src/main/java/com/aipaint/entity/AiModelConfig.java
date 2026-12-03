package com.aipaint.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * AI模型配置表：通过 config_key 获取对应的模型名称
 */
@Data
@TableName("ai_model_config")
public class AiModelConfig {
    @TableId(type = IdType.AUTO)
    private Long id;
    /** 配置键，如 view_model（识图模型） */
    private String configKey;
    /** 模型名称，如 qwen3.7-plus */
    private String modelName;
    /** 备注 */
    private String remark;
    private Date createTime;
    private Date updateTime;
}
