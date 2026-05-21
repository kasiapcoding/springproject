package com.example.springproject.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtil {

    // secret key - used to sign and validate token
    private final SecretKey secretKey = Keys.hmacShaKeyFor(
            "mySecretKey12345mySecretKey12345".getBytes()  // must be 32+ chars!
    );

    // token valid for 10 hours
    private final long EXPIRATION = 1000 * 60 * 60 * 10;

    // generate token from username
    public String generateToken(String username) {
        return Jwts.builder()
                .subject(username)                             // who the token is for
                .issuedAt(new Date())                          // when created
                .expiration(new Date(System.currentTimeMillis() + EXPIRATION)) // when expires
                .signWith(secretKey)                           // sign with secret key
                .compact();                                    // build the token string
    }

    // extract username from token
    public String extractUsername(String token) {
        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }

    // validate token
    public boolean validateToken(String token) {
        try {
            Jwts.parser()
                    .verifyWith(secretKey)
                    .build()
                    .parseSignedClaims(token);
            return true;   // ← valid!
        } catch (Exception e) {
            return false;  // ← invalid or expired!
        }
    }
}