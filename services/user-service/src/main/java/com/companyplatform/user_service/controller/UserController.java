package com.companyplatform.user_service.controller;

import com.companyplatform.user_service.entity.UserEntity;
import com.companyplatform.user_service.service.UserService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/me")
    public UserEntity me(
            @RequestHeader("X-User-Username") String username,
            @RequestHeader("X-User-Role") String role
    ) {
        return userService.getOrCreateUser(username, role);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/stats")
    public Map<String, Long> stats() {
        return userService.getStats();
    }

    @GetMapping("/test")
    public Map<String, String> test() {
        return Map.of("message", "User service público OK");
    }
}
