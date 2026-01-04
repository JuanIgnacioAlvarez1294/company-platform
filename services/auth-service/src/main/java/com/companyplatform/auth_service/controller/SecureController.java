package com.companyplatform.auth_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SecureController {

    @GetMapping("/secure/test")
    public String secureTest() {
        return "JWT IS VALID - ACCESS GRANTED";
    }
}