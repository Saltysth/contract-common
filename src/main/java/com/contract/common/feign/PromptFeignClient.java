package com.contract.common.feign;

import com.contract.common.constant.FeignApiPath;
import com.contract.common.constant.FeignServiceName;
import com.contract.common.feign.dto.PromptFeignDTO;
import com.contract.common.feign.dto.PromptPageResultFeignDTO;
import com.contract.common.feign.dto.PromptQueryFeignDTO;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 提示词Feign客户端接口
 * 用于微服务间调用，提供提示词相关的查询和状态管理功能
 */
@FeignClient(
    name = FeignServiceName.CONTRACT_MANAGEMENT_SERVICE,
    contextId = "PromptFeignClient",
    path = FeignApiPath.PROMPT_BASE_PATH,
    fallback = PromptFeignClientFallback.class
)
@Validated
public interface PromptFeignClient {

    /**
     * 根据ID查询提示词详情
     *
     * @param id 提示词ID
     * @return 提示词详情
     */
    @GetMapping(FeignApiPath.PROMPT_DETAIL_PATH)
    PromptFeignDTO getPromptById(@PathVariable("id") @NotNull @Positive Long id);

    /**
     * 查询启用的提示词列表
     *
     * @return 启用的提示词列表
     */
    @GetMapping(FeignApiPath.PROMPT_ENABLED_LIST_PATH)
    List<PromptFeignDTO> getEnabledPrompts();

    /**
     * 按类型查询启用的提示词
     *
     * @param type 提示词类型
     * @return 指定类型的启用提示词列表
     */
    @GetMapping(FeignApiPath.PROMPT_ENABLED_BY_TYPE_PATH)
    List<PromptFeignDTO> getEnabledPromptsByType(@PathVariable("type") String type);

    /**
     * 分页查询提示词
     *
     * @param queryDTO 查询条件
     * @return 分页查询结果
     */
    @PostMapping(FeignApiPath.PROMPT_SEARCH_PATH)
    PromptPageResultFeignDTO searchPrompts(@RequestBody PromptQueryFeignDTO queryDTO, @RequestHeader(name = "X-Internal-Auth-Secret", required = false) String authHeader);

    @PostMapping(FeignApiPath.PROMPT_SEARCH_PATH)
    PromptPageResultFeignDTO searchPrompts(@RequestBody PromptQueryFeignDTO queryDTO);

    /**
     * 启用提示词
     *
     * @param id 提示词ID
     * @return 操作结果
     */
    @PutMapping(FeignApiPath.PROMPT_ENABLE_PATH)
    Boolean enablePrompt(@PathVariable("id") @NotNull @Positive Long id);

    /**
     * 禁用提示词
     *
     * @param id 提示词ID
     * @return 操作结果
     */
    @PutMapping(FeignApiPath.PROMPT_DISABLE_PATH)
    Boolean disablePrompt(@PathVariable("id") @NotNull @Positive Long id);
}