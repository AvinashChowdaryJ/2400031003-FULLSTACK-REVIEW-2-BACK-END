package com.fsad.achievementtracker.repository;

import com.fsad.achievementtracker.model.Achievement;
import com.fsad.achievementtracker.model.AchievementStatus;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AchievementRepository extends JpaRepository<Achievement, Long> {
List<Achievement> findByStudentId(Long studentId);
List<Achievement> findByStatus(AchievementStatus status);
}

