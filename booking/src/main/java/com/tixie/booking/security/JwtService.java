package com.tixie.booking.security;

import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.function.Function;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {
    
    private final SecretKey signingKey;

    public JwtService(@Value("${jwt.secret}") String secret) {
            this.signingKey = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    public Claims extractAllClaims(String token) {
     return Jwts.parser()
            .verifyWith(signingKey)
            .build()
            .parseSignedClaims(token)
            .getPayload(); 
    }

    public boolean isTokenExpired(String token) {
        return extractAllClaims(token).getExpiration().before(new Date());
    }

    public String generateServiceToken() {
    Date now = new Date();
    return Jwts.builder()
            .subject("booking-service")
            .claim("role", "ROLE_SERVICE")
            .issuedAt(now)
            .expiration(new Date(now.getTime() + 5 * 60 * 1000)) // 5 minutes
            .signWith(signingKey, Jwts.SIG.HS256)
            .compact();
}
}
