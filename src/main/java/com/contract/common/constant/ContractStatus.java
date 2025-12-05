package com.contract.common.constant;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;
import java.util.List;

/**
 * 合同状态枚举 @see ExecutorStatus
 *
 * @author SaltyFish
 * @since 1.0.0
 */
@Deprecated
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public enum ContractStatus {
    /**
     * 草稿
     */
    DRAFT("草稿"),
    
    /**
     * 待审核
     */
    PENDING_REVIEW("待审核"),
    
    /**
     * 审核中
     */
    UNDER_REVIEW("审核中"),
    
    /**
     * 审核通过
     */
    APPROVED("审核通过"),
    
    /**
     * 审核拒绝
     */
    REJECTED("审核拒绝"),
    
    /**
     * 待签署
     */
    PENDING_SIGNATURE("待签署"),
    
    /**
     * 已签署
     */
    SIGNED("已签署"),
    
    /**
     * 生效中
     */
    ACTIVE("生效中"),
    
    /**
     * 已到期
     */
    EXPIRED("已到期"),
    
    /**
     * 已终止
     */
    TERMINATED("已终止"),
    
    /**
     * 已归档
     */
    ARCHIVED("已归档"),
    
    /**
     * 已取消
     */
    CANCELLED("已取消");
    
    private final String displayName;
    

    /**
     * 检查是否可以转换到目标状态
     *
     * @param targetStatus 目标状态
     * @return 是否可以转换
     */
    public boolean canTransitionTo(ContractStatus targetStatus) {
        return switch (this) {
            case DRAFT -> Arrays.asList(PENDING_REVIEW, CANCELLED).contains(targetStatus);
            case PENDING_REVIEW -> Arrays.asList(UNDER_REVIEW, CANCELLED).contains(targetStatus);
            case UNDER_REVIEW -> Arrays.asList(APPROVED, REJECTED).contains(targetStatus);
            case APPROVED -> Arrays.asList(PENDING_SIGNATURE, CANCELLED).contains(targetStatus);
            case REJECTED -> Arrays.asList(DRAFT, CANCELLED).contains(targetStatus);
            case PENDING_SIGNATURE -> Arrays.asList(SIGNED, CANCELLED).contains(targetStatus);
            case SIGNED -> Arrays.asList(ACTIVE, TERMINATED).contains(targetStatus);
            case ACTIVE -> Arrays.asList(EXPIRED, TERMINATED, ARCHIVED).contains(targetStatus);
            case EXPIRED, TERMINATED -> List.of(ARCHIVED).contains(targetStatus);
            case ARCHIVED, CANCELLED -> false; // 终态，不能再转换
            default -> false;
        };
    }
}