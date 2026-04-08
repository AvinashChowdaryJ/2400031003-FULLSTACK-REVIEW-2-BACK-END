package com.fsad.achievementtracker.controller;
import com.fsad.achievementtracker.model.User;
import jakarta.validation.constraints.NotBlank;
import com.fsad.achievementtracker.dto.AuthDtos;
import com.fsad.achievementtracker.dto.AuthDtos.UserResponse;
import com.fsad.achievementtracker.service.UserService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
	private final UserService userService;

	@GetMapping("/students")
	public List<UserResponse> getStudents() {
	    return userService.getStudents();
	}

	@GetMapping("/leaderboard")
	public List<UserResponse> getLeaderboard() {
	    return userService.getLeaderboard();
	}

	@PatchMapping("/{id}")
	public UserResponse updateProfile(
	    @PathVariable Long id,
	    @Valid @RequestBody AuthDtos.UpdateProfileRequest request
	) {
	    return userService.updateProfile(id, request.name(), request.department());
	}

}

