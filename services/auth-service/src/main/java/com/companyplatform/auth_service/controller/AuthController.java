package com.companyplatform.auth_service.controller;

import com.companyplatform.auth_service.dto.LoginRequest;
import com.companyplatform.auth_service.dto.LoginResponse;
import com.companyplatform.auth_service.model.User;
import com.companyplatform.auth_service.security.JwtUtil;
import com.companyplatform.auth_service.service.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;
    private final JwtUtil jwtUtil;

    public AuthController(AuthService authService, JwtUtil jwtUtil) {
        this.authService = authService;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {

        User user = authService.authenticate(
                request.getUsername(),
                request.getPassword()
        );

        String token = jwtUtil.generateToken(
                user.getUsername(),
                user.getRole()
        );

        return new LoginResponse(token);
    }
}