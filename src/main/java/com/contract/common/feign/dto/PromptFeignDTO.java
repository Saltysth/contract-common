package com.contract.common.feign.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.UtilityClass;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 提示词Feign数据传输对象
 * 用于微服务间调用，只包含核心业务字段
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PromptFeignDTO {

    /**
     * 提示词ID
     */
    private Long id;

    /**
     * 提示词名称
     */
    private String promptName;

    /**
     * 提示词类型 (INNER/CUSTOM)
     */
    private String promptType;

    /**
     * 提示词角色 (SYSTEM/USER/ASSISTANT)
     */
    private String promptRole;

    /**
     * 提示词内容
     */
    private String promptContent;

    /**
     * 是否启用
     */
    private Boolean enabled;

    /**
     * 响应格式
     */
    private String responseFormat;

    /**
     * 备注
     */
    private String remark;

    /**
     * 创建者ID
     */
    private Long createdBy;

    /**
     * 更新者ID
     */
    private Long updatedBy;

    /**
     * 创建时间
     */
    private LocalDateTime createdTime;

    /**
     * 更新时间
     */
    private LocalDateTime updatedTime;

    /**
     * 对象版本号
     */
    private Long objectVersionNumber;

}