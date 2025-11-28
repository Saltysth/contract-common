package com.contract.common.dto;

import lombok.Data;

/**
 * 删除条款抽取响应DTO
 * 用于Feign客户端
 *
 * @author SaltyFish
 * @since 1.0.0
 */
@Data
public class DeleteClauseExtractionResponse {

    private Long contractId;

    private Boolean success;

    private String message;

    public static DeleteClauseExtractionResponse success(Long contractId) {
        DeleteClauseExtractionResponse response = new DeleteClauseExtractionResponse();
        response.setContractId(contractId);
        response.setSuccess(true);
        response.setMessage("删除成功");
        return response;
    }

    public static DeleteClauseExtractionResponse error(Long contractId, String errorMessage) {
        DeleteClauseExtractionResponse response = new DeleteClauseExtractionResponse();
        response.setContractId(contractId);
        response.setSuccess(false);
        response.setMessage(errorMessage);
        return response;
    }
}