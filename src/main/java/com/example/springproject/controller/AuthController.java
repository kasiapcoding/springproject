package com.example.springproject.controller;

import com.example.springproject.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final JwtUtil jwtUtil;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> request) {

        String username = request.get("username");
        String password = request.get("password");

        // hardcoded credentials for demo
        // in real world → check against DB!
        if ("admin".equals(username) && "admin".equals(password)) {

            // generate JWT token
            String token = jwtUtil.generateToken(username);

            // return token to user
            return ResponseEntity.ok(Map.of("token", token));

        } else {
            return ResponseEntity
                    .status(401)
                    .body(Map.of("error", "Invalid credentials!"));
        }
    }
}