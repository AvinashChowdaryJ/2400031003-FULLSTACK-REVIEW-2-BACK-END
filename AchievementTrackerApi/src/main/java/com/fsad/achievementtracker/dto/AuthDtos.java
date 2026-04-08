package com.fsad.achievementtracker.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class AuthDtos {

    public record LoginRequest(
        @Email @NotBlank String email,
        @NotBlank String password
    ) {}

    public record SignupRequest(
        @NotBlank String name,
        @Email @NotBlank String email,
        @NotBlank String password,
        @NotBlank String department
    ) {}

    public record ResetPasswordRequest(
        @Email @NotBlank String email,
        @NotBlank String newPassword
    ) {}

    public record UpdateProfileRequest(
        @NotBlank String name,
        @NotBlank String department
    ) {}

    public record AuthResponse(
        boolean success,
        String message,
        UserResponse user
    ) {}

    public record UserResponse(
        Long id,
        String uid,
        String name,
        String email,
        String role,
        String department,
        Integer points,
        String tier
    ) {}
}