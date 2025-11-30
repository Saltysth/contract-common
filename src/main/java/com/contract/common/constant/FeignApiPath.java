package com.contract.common.constant;

import lombok.experimental.UtilityClass;

/**
 * Feign API路径常量
 * 统一管理Feign接口的路径定义
 *
 * @author SaltyFish
 * @since 1.0.0
 */
@UtilityClass
public final class FeignApiPath {

    /**
     * 合同管理Feign接口基础路径
     */
    public static final String CONTRACT_BASE_PATH = "/contract-management/feign/v1/contracts";

    /**
     * 合同详情查询路径
     */
    public static final String CONTRACT_DETAIL_PATH = "/{id}";
    public static final String CONTRACT_DELETE_PATH = "/{id}";
    public static final String CONTRACT_CREATE_PATH = "/{uuid}";
    public static final String CONTRACT_UPDATE_PATH = "/{id}";

    /**
     * 合同列表查询路径
     */
    public static final String CONTRACT_SEARCH_PATH = "/search";

    /**
     * 提示词管理Feign接口基础路径
     */
    public static final String PROMPT_BASE_PATH = "/contract-management/feign/v1/prompts";

    /**
     * 提示词详情查询路径
     */
    public static final String PROMPT_DETAIL_PATH = "/{id}";

    /**
     * 提示词状态管理路径
     */
    public static final String PROMPT_ENABLE_PATH = "/{id}/enable";
    public static final String PROMPT_DISABLE_PATH = "/{id}/disable";

    /**
     * 提示词列表查询路径
     */
    public static final String PROMPT_SEARCH_PATH = "/search";
    public static final String PROMPT_ENABLED_LIST_PATH = "/enabled";
    public static final String PROMPT_ENABLED_BY_TYPE_PATH = "/enabled/{type}";

    /**
     * 审查规则管理Feign接口基础路径
     */
    public static final String REVIEW_RULE_BASE_PATH = "/contract-management/feign/v1/review-rules";

    /**
     * 审查规则详情查询路径
     */
    public static final String REVIEW_RULE_DETAIL_PATH = "/{id}";

    /**
     * 审查规则状态管理路径
     */
    public static final String REVIEW_RULE_ENABLE_PATH = "/{id}/enable";
    public static final String REVIEW_RULE_DISABLE_PATH = "/{id}/disable";

    /**
     * 审查规则列表查询路径
     */
    public static final String REVIEW_RULE_SEARCH_PATH = "/search";
    public static final String REVIEW_RULE_ENABLED_LIST_PATH = "/enabled";
    public static final String REVIEW_RULE_APPLICABLE_PATH = "/applicable";

    /**
     * 条款抽取触发路径
     */
    public static final String CLAUSE_EXTRACTION_TRIGGER_PATH = "/contract/{contractId}/trigger";

    /**
     * 条款抽取删除路径
     */
    public static final String CLAUSE_EXTRACTION_DELETE_PATH = "/contract/{contractId}";


    /**
     * 条款抽取管理Feign接口基础路径
     */
    public static final String CLAUSE_EXTRACTION_BASE_PATH = "/contract-management/feign/v1/clause-extractions";

    /**
     * 条款管理Feign接口基础路径
     */
    public static final String CLAUSE_BASE_PATH = "/contract-management/feign/v1/clauses";

    /**
     * 条款详情查询路径
     */
    public static final String CLAUSE_DETAIL_PATH = "/{id}";

    /**
     * 根据抽取任务ID查询条款路径
     */
    public static final String CLAUSE_BY_EXTRACTION_TASK_PATH = "/extraction-task/{extractionTaskId}";

    /**
     * 根据合同ID查询条款路径
     */
    public static final String CLAUSE_BY_CONTRACT_PATH = "/contract/{contractId}";

    /**
     * 条款列表查询路径
     */
    public static final String CLAUSE_SEARCH_PATH = "/search";

}