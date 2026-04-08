package com.fsad.achievementtracker.controller;

import com.fsad.achievementtracker.dto.AuthDtos.AuthResponse;
import com.fsad.achievementtracker.dto.AuthDtos.LoginRequest;
import com.fsad.achievementtracker.dto.AuthDtos.ResetPasswordRequest;
import com.fsad.achievementtracker.dto.AuthDtos.SignupRequest;
import com.fsad.achievementtracker.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }

    @PostMapping("/signup")
    public AuthResponse signup(@Valid @RequestBody SignupRequest request) {
        return authService.signup(request);
    }

    @PostMapping("/reset-password")
    public AuthResponse resetPassword(@Valid @RequestBody ResetPasswordRequest request) {
        return authService.resetPassword(request);
    }
}