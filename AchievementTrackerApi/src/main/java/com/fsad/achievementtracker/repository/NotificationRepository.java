package com.fsad.achievementtracker.repository;

import com.fsad.achievementtracker.model.Notification;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
List<Notification> findByUserIdOrderByTimestampDesc(Long userId);
}