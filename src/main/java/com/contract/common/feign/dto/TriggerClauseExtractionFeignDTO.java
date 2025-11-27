package com.contract.common.feign.dto;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 触发条款抽取Feign DTO
 *
 * @author SaltyFish
 * @since 1.0.0
 */
@Data
public class TriggerClauseExtractionFeignDTO {

    private Long contractId;

    private Long extractionId;

    private String attachmentUuid;

    private String extractionStatus;

    private Boolean isNewTask;

    private String message;

    private LocalDateTime createdTime;
}