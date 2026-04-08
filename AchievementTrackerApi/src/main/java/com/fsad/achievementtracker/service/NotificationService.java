package com.fsad.achievementtracker.service;

import com.fsad.achievementtracker.dto.NotificationDtos.NotificationResponse;
import com.fsad.achievementtracker.model.Notification;
import com.fsad.achievementtracker.model.User;
import com.fsad.achievementtracker.repository.NotificationRepository;
import com.fsad.achievementtracker.repository.UserRepository;
import com.fsad.achievementtracker.util.MapperUtil;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;

    public List<NotificationResponse> getByUserId(Long userId) {
        return notificationRepository.findByUserIdOrderByTimestampDesc(userId)
            .stream()
            .map(MapperUtil::toNotificationResponse)
            .toList();
    }

    public void markRead(Long notificationId) {
        Notification notification = notificationRepository.findById(notificationId)
            .orElseThrow(() -> new IllegalArgumentException("Notification not found"));
        notification.setRead(true);
        notificationRepository.save(notification);
    }

    public void markAllRead(Long userId) {
        List<Notification> notifications = notificationRepository.findByUserIdOrderByTimestampDesc(userId);
        for (Notification notification : notifications) {
            notification.setRead(true);
        }
        notificationRepository.saveAll(notifications);
    }

    public void createStatusNotification(User user, String achievementTitle, String event, String status) {
        // Optional safety check
        if (user != null && user.getId() != null) {
            userRepository.findById(user.getId())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        }

        Notification notification = Notification.builder()
            .user(user)
            .achievementTitle(achievementTitle)
            .event(event)
            .status(status)
            .read(false)
            .timestamp(System.currentTimeMillis())
            .build();

        notificationRepository.save(notification);
    }
}