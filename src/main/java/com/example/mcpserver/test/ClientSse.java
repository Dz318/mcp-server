package com.example.mcpserver.test;/***
 * Created by dz on 2025/9/15
 */

import io.modelcontextprotocol.client.transport.WebFluxSseClientTransport;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * @author dz
 * @version 1.0
 * @description
 * @createDate 2025/9/15 16:36
 **/
public class ClientSse {
    public static void main(String[] args) {
        WebFluxSseClientTransport transport = new WebFluxSseClientTransport(WebClient.builder().baseUrl("http://localhost:8080"));
        new SampleClient(transport).run();
    }
}
