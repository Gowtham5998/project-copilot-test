package com.example.login.service;

import com.example.login.dto.LoginResponse;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class AuthService {

    @Value("${jwt.secret}")
    private String jwtSecret;

    @Value("${jwt.expiration}")
    private long jwtExpiration;

    private final Map<String, String> users = new HashMap<>();

    public AuthService() {
        // Initialize demo users
        users.put("demo@example.com", "password123");
        users.put("user@example.com", "user123");
    }

    public LoginResponse authenticate(String email, String password) {
        if (!users.containsKey(email)) {
            throw new RuntimeException("User not found");
        }

        String storedPassword = users.get(email);
        if (!storedPassword.equals(password)) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = generateToken(email);
        return new LoginResponse(true, token, email);
    }

    private String generateToken(String email) {
        SecretKey key = Keys.hmacShaKeyFor(jwtSecret.getBytes());
        
        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + jwtExpiration))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    public boolean validateToken(String token) {
        try {
            SecretKey key = Keys.hmacShaKeyFor(jwtSecret.getBytes());
            Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
