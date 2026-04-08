package com.fsad.achievementtracker.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class AchievementDtos {

    public record CreateAchievementRequest(
        @NotNull Long studentId,
        @NotBlank String event,
        @NotBlank String category,
        @NotBlank String title,
        @NotBlank String date,
        String image
    ) {}

    public record UpdateStatusRequest(
        @NotBlank String status,
        String adminNote
    ) {}

    public record AchievementResponse(
        Long id,
        String student,
        String studentId,
        String event,
        String category,
        String title,
        String date,
        String image,
        String status,
        String adminNote,
        Integer points
    ) {}
}