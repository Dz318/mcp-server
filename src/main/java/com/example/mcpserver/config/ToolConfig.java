package com.example.mcpserver.config;/***
 * Created by dz on 2025-9-15
 */

import com.example.mcpserver.service.WeatherService;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

/**
 * @author dz
 * @version 1.0
 * @description
 * @createDate 2025-9-15 15:01
 **/
@Component
public class ToolConfig {
    @Bean
    public ToolCallbackProvider myTools(WeatherService weatherService){
        return MethodToolCallbackProvider.builder().toolObjects(weatherService).build();
    }
}
