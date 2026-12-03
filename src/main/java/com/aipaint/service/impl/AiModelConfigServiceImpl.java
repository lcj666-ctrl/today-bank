package com.aipaint.service.impl;

import com.aipaint.entity.AiModelConfig;
import com.aipaint.mapper.AiModelConfigMapper;
import com.aipaint.service.AiModelConfigService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * AI模型配置服务实现类
 */
@Slf4j
@Service
public class AiModelConfigServiceImpl implements AiModelConfigService {

    @Resource
    private AiModelConfigMapper aiModelConfigMapper;

    @Override
    public String getModelName(String configKey) {
        AiModelConfig config = aiModelConfigMapper.selectOne(
                new QueryWrapper<AiModelConfig>().eq("config_key", configKey));
        if (config == null) {
            log.warn("未找到AI模型配置, configKey: {}", configKey);
            return null;
        }
        return config.getModelName();
    }
}
