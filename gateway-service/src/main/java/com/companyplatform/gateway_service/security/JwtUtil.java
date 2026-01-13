package com.companyplatform.gateway_service.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import java.nio.charset.StandardCharsets;
import java.security.Key;

public class JwtUtil {

    // 1. Clave secreta idéntica a la del Auth-Service
    private static final String SECRET_STRING = "my-super-secret-key-my-super-secret-key";
    private final Key key = Keys.hmacShaKeyFor(SECRET_STRING.getBytes(StandardCharsets.UTF_8));

    public JwtUtil() {
    }

    // 2. Método interno para extraer todos los datos del token
    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    // 3. Valida si el token es correcto y no ha expirado
    public boolean validateToken(String token) {
        try {
            extractAllClaims(token);
            return true;
        } catch (Exception e) {
            // Aquí puedes agregar un System.out.println(e.getMessage()) para debuggear fallos de firma
            return false;
        }
    }

    // 4. Métodos de extracción solicitados
    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }

    public String extractRole(String token) {
        return extractAllClaims(token).get("role", String.class);
    }

    // Métodos antiguos (opcionales, por si los usas en otro lado)
    public String getUsername(String token) {
        return extractUsername(token);
    }

    public String getRole(String token) {
        return extractRole(token);
    }
}