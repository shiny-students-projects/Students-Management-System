package com.example.students.service;

import org.springframework.stereotype.Service;

import com.example.students.entity.AppUser;
import com.example.students.repository.AppUserRepository;

@Service
public class AppUserService {

    private final AppUserRepository appUserRepository;
    private final PasswordUtil passwordUtil;

    // Constructor
    public AppUserService(
            AppUserRepository appUserRepository,
            PasswordUtil passwordUtil) {

        this.appUserRepository = appUserRepository;
        this.passwordUtil = passwordUtil;
    }

    // REGISTER USER
    public String registerUser(AppUser user) throws Exception {

        if (user == null) {
            return "Invalid user details";
        }

        if (user.getEmail() == null || user.getEmail().isBlank()) {
            return "Email cannot be empty";
        }

        if (user.getPasswordHash() == null ||
                user.getPasswordHash().isBlank()) {
            return "Password cannot be empty";
        }

        if (appUserRepository.findByEmail(user.getEmail()).isPresent()) {
            return "Email already registered";
        }

        String hashedPassword =
                passwordUtil.hashPassword(user.getPasswordHash());

        user.setPasswordHash(hashedPassword);

        appUserRepository.save(user);

        return "Registration successful";
    }

    // LOGIN USER
    public String loginUser(String email, String password) throws Exception {

        if (email == null || email.isBlank() ||
                password == null || password.isBlank()) {
            return "Invalid email or password";
        }

        AppUser user = appUserRepository
                .findByEmail(email)
                .orElse(null);

        if (user == null) {
            return "Invalid email or password";
        }

        boolean isValid = passwordUtil.verifyPassword(
                password,
                user.getPasswordHash()
        );

        if (isValid) {
            return "Login successful";
        }

        return "Invalid email or password";
    }
}