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
    public RouteLocator routes(
            RouteLocatorBuilder builder,
            JwtAuthenticationFilter jwtAuthenticationFilter
    ) {
        return builder.routes()

                // 🔓 AUTH (login público)
                .route("auth-service", r -> r
                        .path("/auth/**")
                        .uri("lb://AUTH-SERVICE")
                )

                // 🔐 ADMIN
                .route("admin-routes", r -> r
                        .path("/admin/**")
                        .uri("lb://AUTH-SERVICE")
                )

                // 🔐 USER
                .route("user-routes", r -> r
                        .path("/user/**")
                        .uri("lb://AUTH-SERVICE")
                )

                .build();
    }
}
