package com.contract.common.feign;

import com.contract.common.feign.dto.PromptFeignDTO;
import com.contract.common.feign.dto.PromptPageResultFeignDTO;
import com.contract.common.feign.dto.PromptQueryFeignDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;

/**
 * 提示词Feign客户端降级处理
 * 当合同管理服务不可用时提供降级响应
 */
@Slf4j
@Component
public class PromptFeignClientFallback implements PromptFeignClient {

    @Override
    public PromptFeignDTO getPromptById(Long id) {
        log.warn("合同管理服务不可用，无法查询提示词详情，提示词ID: {}", id);
        return null;
    }

    @Override
    public List<PromptFeignDTO> getEnabledPrompts() {
        log.warn("合同管理服务不可用，无法查询启用的提示词列表");
        return Collections.emptyList();
    }

    @Override
    public List<PromptFeignDTO> getEnabledPromptsByType(String type) {
        log.warn("合同管理服务不可用，无法按类型查询启用的提示词，类型: {}", type);
        return Collections.emptyList();
    }

    @Override
    public PromptPageResultFeignDTO searchPrompts(PromptQueryFeignDTO queryDTO) {
        log.warn("合同管理服务不可用，无法分页查询提示词，查询条件: {}", queryDTO);
        return PromptPageResultFeignDTO.Builder.empty();
    }

    @Override
    public PromptPageResultFeignDTO searchPrompts(PromptQueryFeignDTO queryDTO, String authHeader) {
        log.warn("合同管理服务不可用，无法分页查询提示词，查询条件: {}", queryDTO);
        return PromptPageResultFeignDTO.Builder.empty();
    }

    @Override
    public Boolean enablePrompt(Long id) {
        log.warn("合同管理服务不可用，无法启用提示词，提示词ID: {}", id);
        return false;
    }

    @Override
    public Boolean disablePrompt(Long id) {
        log.warn("合同管理服务不可用，无法禁用提示词，提示词ID: {}", id);
        return false;
    }
}