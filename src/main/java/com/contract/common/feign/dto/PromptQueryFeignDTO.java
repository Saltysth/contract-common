package com.contract.common.feign.dto;

import lombok.Data;
import lombok.experimental.UtilityClass;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 提示词查询Feign数据传输对象
 * 用于微服务间调用，支持灵活的查询条件
 */
@Data
public class PromptQueryFeignDTO {

    /**
     * 提示词名称（模糊查询）
     */
    private String promptName;

    /**
     * 提示词类型列表
     */
    private List<String> promptTypeList;

    /**
     * 提示词角色列表
     */
    private List<String> promptRoleList;

    /**
     * 是否启用
     */
    private Boolean enabled;

    /**
     * 创建者ID列表
     */
    private List<Long> createdByList;

    /**
     * 创建时间范围 - 开始时间
     */
    private LocalDateTime createdTimeStart;

    /**
     * 创建时间范围 - 结束时间
     */
    private LocalDateTime createdTimeEnd;

    /**
     * 更新时间范围 - 开始时间
     */
    private LocalDateTime updatedTimeStart;

    /**
     * 更新时间范围 - 结束时间
     */
    private LocalDateTime updatedTimeEnd;

    /**
     * 关键词搜索（搜索名称、内容、备注）
     */
    private String keyword;

    /**
     * 是否只查询启用的提示词
     */
    private Boolean onlyEnabled;

    /**
     * 页码（从1开始）
     */
    private Integer pageNum;

    /**
     * 每页大小
     */
    private Integer pageSize;

    /**
     * 排序字段
     */
    private String orderBy;

    /**
     * 排序方向 (ASC/DESC)
     */
    private String orderDirection;

    @UtilityClass
    public static class Builder {
        public PromptQueryFeignDTO createBasicQuery() {
            PromptQueryFeignDTO query = new PromptQueryFeignDTO();
            query.setPageNum(1);
            query.setPageSize(20);
            query.setOrderBy("createdTime");
            query.setOrderDirection("DESC");
            return query;
        }

        public PromptQueryFeignDTO enabledOnly() {
            PromptQueryFeignDTO query = createBasicQuery();
            query.setOnlyEnabled(true);
            query.setEnabled(true);
            return query;
        }

        public PromptQueryFeignDTO byType(String promptType) {
            PromptQueryFeignDTO query = enabledOnly();
            query.setPromptTypeList(List.of(promptType));
            return query;
        }
    }
}