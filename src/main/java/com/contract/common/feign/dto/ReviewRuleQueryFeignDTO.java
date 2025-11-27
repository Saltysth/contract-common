package com.contract.common.feign.dto;

import lombok.Data;
import lombok.experimental.UtilityClass;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 审查规则查询Feign数据传输对象
 * 用于微服务间调用，支持灵活的查询条件
 */
@Data
public class ReviewRuleQueryFeignDTO {

    /**
     * 规则名称（模糊查询）
     */
    private String ruleName;

    /**
     * 规则类型列表
     */
    private List<String> ruleTypeList;

    /**
     * 适用合同类型列表
     */
    private List<String> applicableContractTypes;

    /**
     * 适用条款类型列表
     */
    private List<String> applicableClauseTypes;

    /**
     * 提示词模式代码列表
     */
    private List<Short> promptModeCodeList;

    /**
     * 是否启用
     */
    private Boolean enabled;

    /**
     * 创建时间范围 - 开始时间
     */
    private LocalDateTime createTimeStart;

    /**
     * 创建时间范围 - 结束时间
     */
    private LocalDateTime createTimeEnd;

    /**
     * 更新时间范围 - 开始时间
     */
    private LocalDateTime updateTimeStart;

    /**
     * 更新时间范围 - 结束时间
     */
    private LocalDateTime updateTimeEnd;

    /**
     * 关键词搜索（搜索名称、内容、备注）
     */
    private String keyword;

    /**
     * 是否只查询启用的规则
     */
    private Boolean onlyEnabled;

    /**
     * 是否只查询适用的规则
     */
    private Boolean onlyApplicable;

    /**
     * 指定合同类型（用于查询适用规则）
     */
    private String contractType;

    /**
     * 指定条款类型（用于查询适用规则）
     */
    private String clauseType;

    /**
     * 页码（从1开始）
     */
    private Integer pageNum;

    /**
     * 每页大小
     */
    private Integer pageSize;

    /**
     * 排序字段
     */
    private String orderBy;

    /**
     * 排序方向 (ASC/DESC)
     */
    private String orderDirection;

    @UtilityClass
    public static class Builder {
        public ReviewRuleQueryFeignDTO createBasicQuery() {
            ReviewRuleQueryFeignDTO query = new ReviewRuleQueryFeignDTO();
            query.setPageNum(1);
            query.setPageSize(20);
            query.setOrderBy("createTime");
            query.setOrderDirection("DESC");
            return query;
        }

        public ReviewRuleQueryFeignDTO enabledOnly() {
            ReviewRuleQueryFeignDTO query = createBasicQuery();
            query.setOnlyEnabled(true);
            query.setEnabled(true);
            return query;
        }

        public ReviewRuleQueryFeignDTO byType(String ruleType) {
            ReviewRuleQueryFeignDTO query = enabledOnly();
            query.setRuleTypeList(List.of(ruleType));
            return query;
        }

        public ReviewRuleQueryFeignDTO applicableForContract(String contractType, String clauseType) {
            ReviewRuleQueryFeignDTO query = enabledOnly();
            query.setOnlyApplicable(true);
            query.setContractType(contractType);
            query.setClauseType(clauseType);
            return query;
        }

        public ReviewRuleQueryFeignDTO forContractType(String contractType) {
            ReviewRuleQueryFeignDTO query = enabledOnly();
            query.setApplicableContractTypes(List.of(contractType, "ALL"));
            return query;
        }
    }
}