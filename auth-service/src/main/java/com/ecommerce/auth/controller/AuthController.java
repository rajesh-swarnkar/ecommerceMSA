package com.ecommerce.auth.controller;

import com.ecommerce.auth.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> request) {

        String username = request.get("username");
        String password = request.get("password");

        // Dummy validation (later DB)

        if ("admin".equals(username) && "password".equals(password)) {

            String token = jwtUtil.generateToken(username, "ADMIN");
            return Map.of("token", token);
        }

        if ("user".equals(username) && "password".equals(password)) {

            String token = jwtUtil.generateToken(username, "USER");
            return Map.of("token", token);
        }
        throw new IllegalArgumentException("Invalid credentials");
    }
}