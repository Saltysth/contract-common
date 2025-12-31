package com.contract.common.feign;

import com.contract.common.feign.dto.ReviewRuleFeignDTO;
import com.contract.common.feign.dto.ReviewRulePageResultFeignDTO;
import com.contract.common.feign.dto.ReviewRuleQueryFeignDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;

/**
 * 审查规则Feign客户端降级处理
 * 当合同管理服务不可用时提供降级响应
 */
@Slf4j
@Component
public class ReviewRuleFeignClientFallback implements ReviewRuleFeignClient {

    @Override
    public ReviewRuleFeignDTO getReviewRuleById(Long id) {
        log.warn("合同管理服务不可用，无法查询审查规则详情，规则ID: {}", id);
        return null;
    }

    @Override
    public List<ReviewRuleFeignDTO> getEnabledReviewRules() {
        log.warn("合同管理服务不可用，无法查询启用的审查规则列表");
        return Collections.emptyList();
    }

    @Override
    public List<ReviewRuleFeignDTO> getApplicableReviewRules(String contractType, String clauseType) {
        log.warn("合同管理服务不可用，无法查询适用的审查规则，合同类型: {}, 条款类型: {}", contractType, clauseType);
        return Collections.emptyList();
    }

    @Override
    public ReviewRulePageResultFeignDTO searchReviewRules(ReviewRuleQueryFeignDTO queryDTO, String authHeader) {
        log.warn("合同管理服务不可用，无法分页查询审查规则，查询条件: {}", queryDTO);
        return ReviewRulePageResultFeignDTO.Builder.empty();
    }

    @Override
    public ReviewRulePageResultFeignDTO searchReviewRules(ReviewRuleQueryFeignDTO queryDTO) {
        log.warn("合同管理服务不可用，无法分页查询审查规则，查询条件: {}", queryDTO);
        return ReviewRulePageResultFeignDTO.Builder.empty();
    }

    @Override
    public Boolean enableReviewRule(Long id) {
        log.warn("合同管理服务不可用，无法启用审查规则，规则ID: {}", id);
        return false;
    }

    @Override
    public Boolean disableReviewRule(Long id) {
        log.warn("合同管理服务不可用，无法禁用审查规则，规则ID: {}", id);
        return false;
    }
}