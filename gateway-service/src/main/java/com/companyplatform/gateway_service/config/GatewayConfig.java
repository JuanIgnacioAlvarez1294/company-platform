package com.companyplatform.gateway_service.config;

import com.companyplatform.gateway_service.security.JwtAuthenticationFilter;
import com.companyplatform.gateway_service.security.JwtUtil;
import io.jsonwebtoken.security.Keys;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.nio.charset.StandardCharsets;

@Configuration
public class GatewayConfig {

    private static final String SECRET =
            "my-super-secret-key-my-super-secret-key";

    @Bean
    public JwtUtil jwtUtil() {
        return new JwtUtil();
    }

    @Bean
    public RouteLocator routes(RouteLocatorBuilder builder) {
        return builder.routes()
                // 🔓 AUTH (Registro y Login)
                .route("auth-service", r -> r
                        .path("/auth/**")
                        .uri("lb://AUTH-SERVICE")
                )
                // 🔐 USERS (Información de perfil, etc)
                .route("user-service", r -> r
                        .path("/users/**")
                        .uri("lb://USER-SERVICE")
                )
                .build();
    }
}
