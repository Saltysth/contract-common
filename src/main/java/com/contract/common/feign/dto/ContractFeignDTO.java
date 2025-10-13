package com.contract.common.feign.dto;

import com.contract.common.constant.ContractStatus;
import com.contract.common.constant.ContractType;
import com.contract.common.constant.Currency;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 合同Feign接口DTO
 * 用于微服务间调用的数据传输
 * 只包含核心字段，避免内部实现细节泄露
 *
 * @author SaltyFish
 * @since 1.0.0
 */
@Data
public class ContractFeignDTO {

    /**
     * 合同ID
     */
    private Long id;

    /**
     * 合同名称
     */
    private String contractName;

    /**
     * 合同类型
     */
    private ContractType contractType;

    /**
     * 合同状态
     */
    private ContractStatus contractStatus;

    /**
     * 甲方信息
     */
    private PartyInfoFeignDTO partyA;

    /**
     * 乙方信息
     */
    private PartyInfoFeignDTO partyB;

    /**
     * 合同金额
     */
    private BigDecimal contractAmount;

    /**
     * 货币类型
     */
    private Currency currency;

    /**
     * 签署日期
     */
    private LocalDate signDate;

    /**
     * 生效日期
     */
    private LocalDate effectiveDate;

    /**
     * 到期日期
     */
    private LocalDate expiryDate;

    /**
     * 附件UUID
     */
    private String attachmentUuid;

    /**
     * 标签列表
     */
    private List<String> tags;

    /**
     * 创建人ID
     */
    private Long createdBy;

    /**
     * 创建时间
     */
    private LocalDateTime createdTime;

    /**
     * 更新时间
     */
    private LocalDateTime updatedTime;

    /**
     * 甲乙方信息Feign DTO
     * 精简版本，只包含核心信息
     */
    @Data
    public static class PartyInfoFeignDTO {
        /**
         * 公司名称
         */
        private String companyName;

        /**
         * 联系方式
         */
        private String contactInfo;
    }
}