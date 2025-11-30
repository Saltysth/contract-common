package com.contract.common.feign.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 条款Feign接口DTO
 * 用于微服务间调用的数据传输
 * 只包含核心字段，避免内部实现细节泄露
 *
 * @author SaltyFish
 * @since 1.0.0
 */
@Data
public class ClauseFeignDTO {

    /**
     * 条款ID
     */
    private Long id;

    /**
     * 抽取任务ID
     */
    private Long extractionTaskId;

    /**
     * 合同ID
     */
    private Long contractId;

    /**
     * 条款类型
     */
    private String clauseType;

    /**
     * 条款类型描述
     */
    private String clauseTypeDescription;

    /**
     * 条款标题
     */
    private String clauseTitle;

    /**
     * 条款内容
     */
    private String clauseContent;

    /**
     * 条款位置（JSON格式）
     */
    private String clausePosition;

    /**
     * 置信度分数
     */
    private BigDecimal confidenceScore;

    /**
     * 提取的实体（JSON格式）
     */
    private String extractedEntities;

    /**
     * 风险等级
     */
    private String riskLevel;

    /**
     * 风险等级描述
     */
    private String riskLevelDescription;

    /**
     * 风险因子（JSON格式）
     */
    private String riskFactors;

    /**
     * 创建时间
     */
    private LocalDateTime createdTime;

    /**
     * 是否有风险
     */
    private Boolean hasRisk;

    /**
     * 是否为高风险
     */
    private Boolean isHighRisk;

    /**
     * 是否有置信度分数
     */
    private Boolean hasConfidenceScore;

    /**
     * 是否有提取的实体
     */
    private Boolean hasExtractedEntities;

    /**
     * 是否有风险因子
     */
    private Boolean hasRiskFactors;
}