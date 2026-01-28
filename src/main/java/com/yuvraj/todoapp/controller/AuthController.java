package com.yuvraj.todoapp.controller;

import com.yuvraj.todoapp.auth.LoginRequest;
import com.yuvraj.todoapp.security.JwtUtil;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtUtil jwtUtil;

    public AuthController(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody LoginRequest request) {

        // TEMP hardcoded user (Day 16 learning step)
        if (!request.getUsername().equals("admin")
                || !request.getPassword().equals("password")) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = jwtUtil.generateToken(request.getUsername());
        return Map.of("token", token);
    }
}
