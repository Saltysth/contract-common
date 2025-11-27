package com.contract.common.dto;

import lombok.Data;


/**
 * 触发条款抽取响应DTO
 * 用于Feign客户端
 *
 * @author SaltyFish
 * @since 1.0.0
 */
@Data
public class TriggerClauseExtractionResponse {

    private Long contractId;

    private Long extractionId;

    private String attachmentUuid;

    private String extractionStatus;

    private String errorMessage;

    private Integer extractedClauseNumber;


    public static TriggerClauseExtractionResponse error(Long contractId, String errorMessage) {
        TriggerClauseExtractionResponse response = new TriggerClauseExtractionResponse();
        response.setContractId(contractId);
        response.setExtractionId(null);
        response.setAttachmentUuid(null);
        response.setExtractionStatus("ERROR");
        response.setErrorMessage(errorMessage);
        return response;
    }
}