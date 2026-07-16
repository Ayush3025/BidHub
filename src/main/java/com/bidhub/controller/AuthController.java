package com.bidhub.controller;

import org.springframework.web.bind.annotation.*;

import com.bidhub.dto.LoginRequest;
import com.bidhub.dto.RegisterRequest;
import com.bidhub.service.UserService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public String register(
            @RequestBody RegisterRequest request) {

        return userService.register(request);
    }
    
    @PostMapping("/login")
    public String login(
            @RequestBody LoginRequest request) {

        return userService.login(request);
    }
}