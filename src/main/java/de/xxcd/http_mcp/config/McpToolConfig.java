package de.xxcd.http_mcp.config;

import de.xxcd.http_mcp.service.CalculatorService;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class McpToolConfig {


    /**
     * 注册计算器工具
     * @param calculatorService 计算器服务
     * @return ToolCallbackProvider
     */
    @Bean
    public ToolCallbackProvider calculatorToolCallbackProvider(CalculatorService calculatorService){
        return MethodToolCallbackProvider.builder()
                .toolObjects(calculatorService)
                .build();
    }
}
