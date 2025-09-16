package com.example.mcpserver.test;/***
 * Created by dz on 2025/9/15
 */

import io.modelcontextprotocol.client.transport.ServerParameters;
import io.modelcontextprotocol.client.transport.StdioClientTransport;

import java.io.File;

/**
 * @author dz
 * @version 1.0
 * @description 使用stdio传输，MCP服务器由客户端自启动，但是需要先构建服务器jar包。
 * @createDate 2025/9/15 16:41
 **/
public class ClientStdio {
    public static void main(String[] args) {
        System.out.println(new File(".").getAbsolutePath());

        var stdioParams = ServerParameters.builder("java")
                .args("-Dspring.ai.mcp.server.stdio=true",
                        "-Dspring.main.web-application-type=none",
                        "-Dlogging.pattern.console=",
                        "-jar",
                        "target/java-mcp-demo-0.0.1-SNAPSHOT.jar")
                .build();

        var transport = new StdioClientTransport(stdioParams);

        new SampleClient(transport).run();
    }
}
