package com.companyplatform.gateway_service.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;

import java.security.Key;

public class JwtUtil {

    private final Key key;

    public JwtUtil(Key key) {
        this.key = key;
    }

    public Claims getClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public String getRole(String token) {
        return getClaims(token).get("role", String.class);
    }
}