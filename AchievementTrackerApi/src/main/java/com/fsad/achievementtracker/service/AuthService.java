package com.fsad.achievementtracker.service;

import com.fsad.achievementtracker.dto.AuthDtos.AuthResponse;
import com.fsad.achievementtracker.dto.AuthDtos.LoginRequest;
import com.fsad.achievementtracker.dto.AuthDtos.ResetPasswordRequest;
import com.fsad.achievementtracker.dto.AuthDtos.SignupRequest;
import com.fsad.achievementtracker.model.Role;
import com.fsad.achievementtracker.model.User;
import com.fsad.achievementtracker.repository.UserRepository;
import com.fsad.achievementtracker.util.MapperUtil;
import com.fsad.achievementtracker.util.TierUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    public AuthResponse login(LoginRequest request) {
        return userRepository.findByEmail(request.email())
            .filter(user -> user.getPassword().equals(request.password()))
            .map(user -> new AuthResponse(true, "Login successful", MapperUtil.toUserResponse(user)))
            .orElse(new AuthResponse(false, "Invalid email or password", null));
    }

    public AuthResponse signup(SignupRequest request) {
        if (userRepository.findByEmail(request.email()).isPresent()) {
            return new AuthResponse(false, "An account with this email already exists.", null);
        }

        User newUser = User.builder()
            .name(request.name())
            .email(request.email())
            .password(request.password())
            .department(request.department())
            .role(Role.STUDENT)
            .points(0)
            .tier(TierUtil.calculateTier(0))
            .build();

        User savedUser = userRepository.save(newUser);
        return new AuthResponse(true, "Signup successful", MapperUtil.toUserResponse(savedUser));
    }

    public AuthResponse resetPassword(ResetPasswordRequest request) {
        return userRepository.findByEmail(request.email())
            .map(user -> {
                user.setPassword(request.newPassword());
                userRepository.save(user);
                return new AuthResponse(true, "Password reset successfully", null);
            })
            .orElse(new AuthResponse(false, "No account found with this email.", null));
    }
}