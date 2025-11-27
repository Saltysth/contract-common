package com.contract.common.feign.dto;

import lombok.Data;
import lombok.experimental.UtilityClass;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 审查规则分页查询结果Feign数据传输对象
 * 用于微服务间调用，统一分页结果格式
 */
@Data
public class ReviewRulePageResultFeignDTO {

    /**
     * 审查规则列表
     */
    private List<ReviewRuleFeignDTO> records;

    /**
     * 总记录数
     */
    private Long total;

    /**
     * 当前页码（从1开始）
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

    @UtilityClass
    public static class Builder {
        public ReviewRulePageResultFeignDTO empty() {
            ReviewRulePageResultFeignDTO result = new ReviewRulePageResultFeignDTO();
            result.setRecords(Collections.emptyList());
            result.setTotal(0L);
            result.setCurrent(1);
            result.setSize(20);
            result.setPages(0);
            result.setHasNext(false);
            result.setHasPrevious(false);
            return result;
        }

        public ReviewRulePageResultFeignDTO of(List<ReviewRuleFeignDTO> records, Long total, Integer current, Integer size) {
            if (records == null) {
                records = Collections.emptyList();
            }

            ReviewRulePageResultFeignDTO result = new ReviewRulePageResultFeignDTO();
            result.setRecords(records);
            result.setTotal(total != null ? total : 0L);
            result.setCurrent(current != null && current > 0 ? current : 1);
            result.setSize(size != null && size > 0 ? size : 20);

            // 计算总页数
            long totalRecords = result.getTotal();
            int pageSize = result.getSize();
            int totalPages = (int) Math.ceil((double) totalRecords / pageSize);
            result.setPages(totalPages);

            // 计算是否有上一页和下一页
            int currentPage = result.getCurrent();
            result.setHasPrevious(currentPage > 1);
            result.setHasNext(currentPage < totalPages);

            return result;
        }

        public ReviewRulePageResultFeignDTO of(List<ReviewRuleFeignDTO> records, Long total, Integer current) {
            return of(records, total, current, 20);
        }

        public ReviewRulePageResultFeignDTO of(List<ReviewRuleFeignDTO> records) {
            return of(records, records != null ? (long) records.size() : 0L, 1, records != null ? records.size() : 20);
        }
    }
}