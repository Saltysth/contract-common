package com.contract.common.feign.dto;

import com.contract.common.constant.ContractStatus;
import com.contract.common.constant.ContractType;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * 合同查询Feign DTO
 * 用于微服务间查询请求
 * 精简版本，只包含常用查询条件
 *
 * @author SaltyFish
 * @since 1.0.0
 */
@Data
public class ContractQueryFeignDTO {

    /**
     * 合同名称（模糊查询）
     */
    private String contractName;

    /**
     * 合同类型列表
     */
    private List<ContractType> contractTypes;

    /**
     * 合同状态列表
     */
    private List<ContractStatus> contractStatuses;

    /**
     * 甲方公司名称（模糊查询）
     */
    private String partyAName;

    /**
     * 乙方公司名称（模糊查询）
     */
    private String partyBName;

    /**
     * 合同金额范围 - 最小值
     */
    private BigDecimal minAmount;

    /**
     * 合同金额范围 - 最大值
     */
    private BigDecimal maxAmount;

    /**
     * 签署日期范围 - 开始日期
     */
    private LocalDate signDateStart;

    /**
     * 签署日期范围 - 结束日期
     */
    private LocalDate signDateEnd;

    /**
     * 生效日期范围 - 开始日期
     */
    private LocalDate effectiveDateStart;

    /**
     * 生效日期范围 - 结束日期
     */
    private LocalDate effectiveDateEnd;

    /**
     * 到期日期范围 - 开始日期
     */
    private LocalDate expiryDateStart;

    /**
     * 到期日期范围 - 结束日期
     */
    private LocalDate expiryDateEnd;

    /**
     * 标签列表（包含任一标签）
     */
    private List<String> tags;

    /**
     * 创建人ID列表
     */
    private List<Long> createdByList;

    /**
     * 是否包含已删除的记录
     * 默认为false，不包含已删除记录
     */
    private Boolean includeDeleted = false;

    /**
     * 分页页码（从1开始）
     */
    private Integer pageNum = 1;

    /**
     * 分页大小
     */
    private Integer pageSize = 20;
}