package com.contract.common.feign.dto;

import lombok.Data;

import java.util.List;

/**
 * 合同分页查询结果Feign DTO
 * 用于微服务间分页数据传输
 *
 * @author SaltyFish
 * @since 1.0.0
 */
@Data
public class ContractPageResultFeignDTO {

    /**
     * 数据列表
     */
    private List<ContractFeignDTO> records;

    /**
     * 总记录数
     */
    private Long total;

    /**
     * 当前页码
     */
    private Integer current;

    /**
     * 每页大小
     */
    private Integer size;

    /**
     * 总页数
     */
    private Integer pages;

    /**
     * 是否有下一页
     */
    private Boolean hasNext;

    /**
     * 是否有上一页
     */
    private Boolean hasPrevious;

    /**
     * 创建空结果
     */
    public static ContractPageResultFeignDTO empty() {
        ContractPageResultFeignDTO result = new ContractPageResultFeignDTO();
        result.setRecords(List.of());
        result.setTotal(0L);
        result.setCurrent(1);
        result.setSize(20);
        result.setPages(0);
        result.setHasNext(false);
        result.setHasPrevious(false);
        return result;
    }

    /**
     * 创建结果
     */
    public static ContractPageResultFeignDTO of(List<ContractFeignDTO> records, Long total, Integer current, Integer size) {
        ContractPageResultFeignDTO result = new ContractPageResultFeignDTO();
        result.setRecords(records);
        result.setTotal(total);
        result.setCurrent(current);
        result.setSize(size);

        // 计算总页数
        int pages = size != null && size > 0 ? (int) Math.ceil((double) total / size) : 0;
        result.setPages(pages);

        // 计算是否有上一页/下一页
        result.setHasNext(current != null && current < pages);
        result.setHasPrevious(current != null && current > 1);

        return result;
    }
}