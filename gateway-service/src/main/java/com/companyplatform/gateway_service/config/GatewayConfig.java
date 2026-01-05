package com.companyplatform.gateway_service.config;

import com.companyplatform.gateway_service.security.JwtAuthenticationFilter;
import com.companyplatform.gateway_service.security.JwtUtil;
import io.jsonwebtoken.security.Keys;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;

import java.nio.charset.StandardCharsets;

@Configuration
public class GatewayConfig {

    private static final String SECRET =
            "my-super-secret-key-my-super-secret-key";

    @Bean
    public JwtUtil jwtUtil() {
        return new JwtUtil(
                Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8))
        );
    }

    @Bean
    public RouteLocator routes(RouteLocatorBuilder builder, JwtUtil jwtUtil) {

        return builder.routes()
                .route("auth-service", r -> r
                        .path("/auth/**")
                        .uri("http://localhost:8081")
                )
                .route("protected-services", r -> r
                        .path("/**")
                        .filters(f -> f.filter(
                                new JwtAuthenticationFilter(jwtUtil)
                        ))
                        .uri("http://localhost:8081")
                )
                .build();
    }
}
