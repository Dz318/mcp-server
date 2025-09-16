package com.example.mcpserver.test;/***
 * Created by dz on 2025/9/15
 */

import io.modelcontextprotocol.client.McpClient;
import io.modelcontextprotocol.spec.McpClientTransport;
import io.modelcontextprotocol.spec.McpSchema;

import java.util.Map;

/**
 * @author dz
 * @version 1.0
 * @description
 * @createDate 2025/9/15 16:40
 **/
public class SampleClient {
    private final McpClientTransport transport;

    public SampleClient(McpClientTransport transport) {
        this.transport = transport;
    }

    public void run() {
        var client = McpClient.sync(this.transport).build();
        client.initialize();
        client.ping();
        // 列出并展示可用的工具
        McpSchema.ListToolsResult toolsList = client.listTools();
        System.out.println("可用工具 = " + toolsList);

        // 获取成都的天气
        McpSchema.CallToolResult weatherForecastResult = client.callTool(new McpSchema.CallToolRequest("getWeather",
                Map.of("cityName", "成都")));
        System.out.println("返回结果: " + weatherForecastResult.content());

        client.closeGracefully();
    }
}
