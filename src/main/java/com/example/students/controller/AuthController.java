package com.example.students.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.students.entity.AppUser;
import com.example.students.dto.LoginRequest;
import com.example.students.service.AppUserService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AppUserService appUserService;

    // Constructor
    public AuthController(AppUserService appUserService) {
        this.appUserService = appUserService;
    }

    // REGISTER API
    @PostMapping("/register")
    public String register(@RequestBody AppUser user)
            throws Exception {

        return appUserService.registerUser(user);
    }

    // LOGIN API
    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request)
            throws Exception {

        return appUserService.loginUser(
            request.getEmail(),
            request.getPassword()
        );
    }
}