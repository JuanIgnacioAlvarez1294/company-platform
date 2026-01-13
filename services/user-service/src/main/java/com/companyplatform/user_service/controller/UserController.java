package com.companyplatform.user_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/users")
public class UserController {

    @GetMapping("/me")
    public Map<String, String> me(
            @RequestHeader(value = "X-User-Username", required = false, defaultValue = "Desconocido") String username,
            @RequestHeader(value = "X-User-Role", required = false, defaultValue = "Ninguno") String role
    ) {
        return Map.of(
                "username", username,
                "role", role,
                "service", "user-service",
                "status", "authenticated"
        );
    }

    @GetMapping("/test")
    public Map<String, String> test() {
        return Map.of("message", "Conexión exitosa desde el Gateway");
    }
}