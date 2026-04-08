package com.fsad.achievementtracker.controller;

import com.fsad.achievementtracker.dto.NotificationDtos.NotificationResponse;
import com.fsad.achievementtracker.service.NotificationService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    @GetMapping("/{userId}")
    public List<NotificationResponse> getByUser(@PathVariable Long userId) {
        return notificationService.getByUserId(userId);
    }

    @PatchMapping("/{id}/read")
    public void markRead(@PathVariable Long id) {
        notificationService.markRead(id);
    }

    @PatchMapping("/{userId}/read-all")
    public void markAllRead(@PathVariable Long userId) {
        notificationService.markAllRead(userId);
    }
}