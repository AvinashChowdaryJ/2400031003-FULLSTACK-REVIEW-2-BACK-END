package com.fsad.achievementtracker.dto;

public class NotificationDtos {

    public record NotificationResponse(
        Long id,
        String userId,
        String achievementTitle,
        String event,
        String status,
        Boolean read,
        Long timestamp
    ) {}
}