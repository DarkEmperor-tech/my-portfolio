package com.example.chatbot.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator routes(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("chat_route", r -> r.path("/gateway/chat/**")
                        .filters(f -> f.rewritePath("/gateway/chat/(?<segment>.*)", "/api/chat/${segment}"))
                        .uri("http://localhost:8080"))
                .build();
    }
}
