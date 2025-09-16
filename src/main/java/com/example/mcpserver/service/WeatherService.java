package com.example.mcpserver.service;/***
 * Created by dz on 2025-9-15
 */

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

/**
 * @author dz
 * @version 1.0
 * @description
 * @createDate 2025-9-15 14:57
 **/
@Service
public class WeatherService {


    // @Tool 标记是一个工具，description 描述工具的作用，方便 AI 识别并调用。
    // @ToolParam 注解标记参数信息，告知 AI 参数是否必填以及含义
    @Tool(description = "根据城市名称获取天气预报信息")
    public String getWeather(@ToolParam(description = "城市") String cityName){
        return cityName+"天气阳光明媚~";
    }

    @Tool(description = "根据城市名称获取空气质量")
    public String getAirQuality(@ToolParam(description = "城市") String cityName){
        return cityName+"控制质量很好 by: dz~";
    }
}
