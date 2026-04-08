package com.fsad.achievementtracker.util;

import com.fsad.achievementtracker.dto.AchievementDtos;
import com.fsad.achievementtracker.dto.AuthDtos;
import com.fsad.achievementtracker.dto.NotificationDtos;
import com.fsad.achievementtracker.model.Achievement;
import com.fsad.achievementtracker.model.Notification;
import com.fsad.achievementtracker.model.User;

public final class MapperUtil {

    private MapperUtil() {
    }

    public static AuthDtos.UserResponse toUserResponse(User user) {
        if (user == null) return null;

        return new AuthDtos.UserResponse(
            user.getId(),
            String.valueOf(user.getId()),
            user.getName(),
            user.getEmail(),
            user.getRole() == null ? null : user.getRole().name().toLowerCase(),
            user.getDepartment(),
            user.getPoints(),
            user.getTier()
        );
    }

    public static AchievementDtos.AchievementResponse toAchievementResponse(Achievement achievement) {
        if (achievement == null) return null;

        String status = null;
        if (achievement.getStatus() != null) {
            String raw = achievement.getStatus().name().toLowerCase();
            status = Character.toUpperCase(raw.charAt(0)) + raw.substring(1);
        }

        return new AchievementDtos.AchievementResponse(
            achievement.getId(),
            achievement.getStudent() == null ? null : achievement.getStudent().getName(),
            achievement.getStudent() == null ? null : String.valueOf(achievement.getStudent().getId()),
            achievement.getEvent(),
            achievement.getCategory(),
            achievement.getTitle(),
            achievement.getDate(),
            achievement.getImage(),
            status,
            achievement.getAdminNote(),
            achievement.getPoints()
        );
    }

    public static NotificationDtos.NotificationResponse toNotificationResponse(Notification notification) {
        if (notification == null) return null;

        return new NotificationDtos.NotificationResponse(
            notification.getId(),
            notification.getUser() == null ? null : String.valueOf(notification.getUser().getId()),
            notification.getAchievementTitle(),
            notification.getEvent(),
            notification.getStatus(),
            notification.getRead(),
            notification.getTimestamp()
        );
    }
}