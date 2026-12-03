package com.aipaint.service;

/**
 * AI模型配置服务
 */
public interface AiModelConfigService {

    /**
     * 根据配置键获取模型名称
     * @param configKey 配置键，如 view_model
     * @return 模型名称，未配置时返回 null
     */
    String getModelName(String configKey);
}
