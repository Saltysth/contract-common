package com.contract.common.feign.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.UtilityClass;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 审查规则Feign数据传输对象
 * 用于微服务间调用，只包含核心业务字段
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReviewRuleFeignDTO {

    /**
     * 规则ID
     */
    private Long id;

    /**
     * 规则名称
     */
    private String ruleName;

    /**
     * 规则类型
     */
    private String ruleType;

    /**
     * 规则类型描述
     */
    private String ruleTypeDescription;

    /**
     * 适用合同类型列表
     */
    private List<String> applicableContractTypes;

    /**
     * 适用条款类型列表
     */
    private List<String> applicableClauseTypes;

    /**
     * 规则内容
     */
    private String ruleContent;

    /**
     * 提示词模式代码
     */
    private Short promptModeCode;

    /**
     * 提示词模式描述
     */
    private String promptModeDescription;

    /**
     * 是否启用
     */
    private Boolean enabled;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

    /**
     * 备注
     */
    private String remark;

    /**
     * 对象版本号
     */
    private Long objectVersionNumber;

    /**
     * 业务判断方法
     */
    public boolean isEnabled() {
        return Boolean.TRUE.equals(enabled);
    }

    public boolean isFallbackRule() {
        return "FALLBACK".equals(ruleType);
    }

    public boolean isExtendedRule() {
        return "EXTENDED".equals(ruleType);
    }

    public boolean isSpecificRule() {
        return "SPECIFIC".equals(ruleType);
    }

    public boolean appliesToAllContracts() {
        return applicableContractTypes == null || applicableContractTypes.isEmpty() ||
               applicableContractTypes.contains("ALL");
    }

    public boolean appliesToAllClauses() {
        return applicableClauseTypes == null || applicableClauseTypes.isEmpty() ||
               applicableClauseTypes.contains("ALL");
    }
}