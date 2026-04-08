package com.fsad.achievementtracker.service;

import com.fsad.achievementtracker.dto.AuthDtos.UserResponse;
import com.fsad.achievementtracker.model.Role;
import com.fsad.achievementtracker.model.User;
import com.fsad.achievementtracker.repository.UserRepository;
import com.fsad.achievementtracker.util.MapperUtil;
import java.util.Comparator;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public List<UserResponse> getStudents() {
        return userRepository.findByRole(Role.STUDENT)
            .stream()
            .map(MapperUtil::toUserResponse)
            .toList();
    }

    public List<UserResponse> getLeaderboard() {
        return userRepository.findByRole(Role.STUDENT)
            .stream()
            .sorted(Comparator.comparing(
                (User user) -> user.getPoints() == null ? 0 : user.getPoints()
            ).reversed())
            .map(MapperUtil::toUserResponse)
            .toList();
    }

    public UserResponse updateProfile(Long userId, String name, String department) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new IllegalArgumentException("User not found"));

        user.setName(name);
        user.setDepartment(department);

        User saved = userRepository.save(user);
        return MapperUtil.toUserResponse(saved);
    }
}