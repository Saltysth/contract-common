package com.contract.common.feign;

import com.contract.common.constant.FeignApiPath;
import com.contract.common.constant.FeignServiceName;
import com.contract.common.feign.dto.ReviewRuleFeignDTO;
import com.contract.common.feign.dto.ReviewRulePageResultFeignDTO;
import com.contract.common.feign.dto.ReviewRuleQueryFeignDTO;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 审查规则Feign客户端接口
 * 用于微服务间调用，提供审查规则相关的查询和状态管理功能
 */
@FeignClient(
    name = FeignServiceName.CONTRACT_MANAGEMENT_SERVICE,
    contextId = "ReviewRuleFeignClient",
    path = FeignApiPath.REVIEW_RULE_BASE_PATH,
    fallback = ReviewRuleFeignClientFallback.class
)
@Validated
public interface ReviewRuleFeignClient {

    /**
     * 根据ID查询审查规则详情
     *
     * @param id 规则ID
     * @return 审查规则详情
     */
    @GetMapping(FeignApiPath.REVIEW_RULE_DETAIL_PATH)
    ReviewRuleFeignDTO getReviewRuleById(@PathVariable("id") @NotNull @Positive Long id);

    /**
     * 查询启用的审查规则列表
     *
     * @return 启用的审查规则列表
     */
    @GetMapping(FeignApiPath.REVIEW_RULE_ENABLED_LIST_PATH)
    List<ReviewRuleFeignDTO> getEnabledReviewRules();

    /**
     * 查询适用的审查规则
     *
     * @param contractType 合同类型
     * @param clauseType 条款类型
     * @return 适用的审查规则列表
     */
    @GetMapping(FeignApiPath.REVIEW_RULE_APPLICABLE_PATH)
    List<ReviewRuleFeignDTO> getApplicableReviewRules(
            @RequestParam(value = "contractType", required = false) String contractType,
            @RequestParam(value = "clauseType", required = false) String clauseType);

    /**
     * 分页查询审查规则
     *
     * @param queryDTO 查询条件
     * @return 分页查询结果
     */
    @PostMapping(FeignApiPath.REVIEW_RULE_SEARCH_PATH)
    ReviewRulePageResultFeignDTO searchReviewRules(@RequestBody ReviewRuleQueryFeignDTO queryDTO, @RequestHeader(name = "X-Internal-Auth-Secret", required = false) String authHeader);

    @PostMapping(FeignApiPath.REVIEW_RULE_SEARCH_PATH)
    ReviewRulePageResultFeignDTO searchReviewRules(@RequestBody ReviewRuleQueryFeignDTO queryDTO);

    /**
     * 启用审查规则
     *
     * @param id 规则ID
     * @return 操作结果
     */
    @PutMapping(FeignApiPath.REVIEW_RULE_ENABLE_PATH)
    Boolean enableReviewRule(@PathVariable("id") @NotNull @Positive Long id);

    /**
     * 禁用审查规则
     *
     * @param id 规则ID
     * @return 操作结果
     */
    @PutMapping(FeignApiPath.REVIEW_RULE_DISABLE_PATH)
    Boolean disableReviewRule(@PathVariable("id") @NotNull @Positive Long id);
}