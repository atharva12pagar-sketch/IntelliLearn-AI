package com.intellilearn.controller;

import com.intellilearn.dto.LoginRequest;
import com.intellilearn.dto.LoginResponse;
import com.intellilearn.dto.RegisterRequest;
import com.intellilearn.dto.RegisterResponse;
import com.intellilearn.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public RegisterResponse register(@Valid @RequestBody RegisterRequest request) {

        return userService.registerUser(request);

    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {

    return userService.loginUser(request);

    }
}