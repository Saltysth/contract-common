package com.contract.common.config;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import jakarta.servlet.http.HttpServletRequest;

/**
 * Feign客户端配置
 * 用于在微服务间调用时传递认证token等请求头信息
 *
 * 使用@Primary注解确保此配置优先于其他可能的Feign配置
 */
@Configuration
@Primary
public class FeignConfig {

    /**
     * Feign请求拦截器
     * 从当前请求上下文中提取Authorization头，并添加到Feign请求中
     * 确保下游服务能够正确进行鉴权
     */
    @Bean
    @Primary
    public RequestInterceptor requestInterceptor() {
        return template -> {
            // 从当前请求上下文中获取请求属性
            ServletRequestAttributes attributes =
                (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();

            if (attributes != null) {
                HttpServletRequest request = attributes.getRequest();

                // 传递Authorization token
                String authorization = request.getHeader("Authorization");
                if (authorization != null && !authorization.isEmpty()) {
                    template.header("Authorization", authorization);
                }

                // 传递其他认证相关的请求头
                String token = request.getHeader("token");
                if (token != null && !token.isEmpty()) {
                    template.header("token", token);
                }

                // 传递用户标识信息（用于保持用户上下文）
                String userId = request.getHeader("userId");
                if (userId != null && !userId.isEmpty()) {
                    template.header("userId", userId);
                }

                String username = request.getHeader("username");
                if (username != null && !username.isEmpty()) {
                    template.header("username", username);
                }

                // 可选：传递租户信息（如果是多租户系统）
                String tenantId = request.getHeader("tenantId");
                if (tenantId != null && !tenantId.isEmpty()) {
                    template.header("tenantId", tenantId);
                }
            }
        };
    }
}
