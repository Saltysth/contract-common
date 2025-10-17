package com.contract.common.feign.dto;

import com.contract.common.constant.Currency;
import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * @author wangcong@SaltyFish
 * @description 合同更新FeignDTO
 * @since 2025/10/17 10:26
 */
@Data
public class UpdateContractFeignRequest {
    private Long id;

    private String contractName;

    private PartyInfoFeignRequest partyA;

    private PartyInfoFeignRequest partyB;

    private BigDecimal contractAmount;

    private Currency currency;

    private LocalDate signDate;

    private LocalDate effectiveDate;

    private LocalDate expiryDate;

    private String description;

    private String attachmentUuid;

    private List<String> tags;

    private Long objectVersionNumber;


    /**
     * 甲乙方信息请求DTO
     */
    @Data
    public static class PartyInfoFeignRequest {

        private String companyName;

        private String contactInfo;

        private String address;
    }
}
