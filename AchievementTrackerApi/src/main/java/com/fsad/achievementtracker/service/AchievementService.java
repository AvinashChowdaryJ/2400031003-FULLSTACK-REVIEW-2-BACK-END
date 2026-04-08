package com.fsad.achievementtracker.service;

import com.fsad.achievementtracker.dto.AchievementDtos.*;
import com.fsad.achievementtracker.model.Achievement;
import com.fsad.achievementtracker.model.AchievementStatus;
import com.fsad.achievementtracker.model.User;
import com.fsad.achievementtracker.repository.AchievementRepository;
import com.fsad.achievementtracker.repository.UserRepository;
import com.fsad.achievementtracker.util.TierUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class AchievementService {

    @Autowired
    private AchievementRepository achievementRepository;

    @Autowired
    private UserRepository userRepository;

    // CREATE achievement
    public AchievementResponse createAchievement(CreateAchievementRequest request) {
        User student = userRepository.findById(request.studentId())
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + request.studentId()));

        int calculatedPoints = calculatePointsForCategory(request.category());

        Achievement achievement = Achievement.builder()
                .student(student)
                .event(request.event())
                .category(request.category())
                .title(request.title())
                .date(request.date())
                .image(request.image())
            .points(calculatedPoints)
                .status(AchievementStatus.PENDING)
                .build();

        Achievement saved = achievementRepository.save(achievement);
        return convertToResponse(saved);
    }

    // READ all achievements
    public List<AchievementResponse> getAllAchievements() {
        return achievementRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    // READ achievements by student
    public List<AchievementResponse> getAchievementsByStudent(Long studentId) {
        return achievementRepository.findByStudentId(studentId).stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    // READ single achievement by ID
    public AchievementResponse getAchievementById(Long id) {
        Achievement achievement = achievementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Achievement not found with id: " + id));
        return convertToResponse(achievement);
    }

    // UPDATE achievement status
    public AchievementResponse updateAchievementStatus(Long id, Map<String, Object> updates) {
        Achievement achievement = achievementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Achievement not found with id: " + id));

        AchievementStatus previousStatus = achievement.getStatus();

        if (updates.containsKey("status")) {
            String status = (String) updates.get("status");
            achievement.setStatus(AchievementStatus.valueOf(status.toUpperCase()));
        }

        if (updates.containsKey("adminNote")) {
            achievement.setAdminNote((String) updates.get("adminNote"));
        }

        Achievement updated = achievementRepository.save(achievement);

        if (previousStatus != updated.getStatus()) {
            recalculateStudentMetrics(updated.getStudent().getId());
        }

        return convertToResponse(updated);
    }

    // DELETE achievement
    public void deleteAchievement(Long id) {
        Achievement achievement = achievementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Achievement not found with id: " + id));
        achievementRepository.delete(achievement);
    }

    // Helper method to convert Achievement to AchievementResponse
    private AchievementResponse convertToResponse(Achievement achievement) {
        int achievementPoints = achievement.getPoints() == null
                ? calculatePointsForCategory(achievement.getCategory())
                : achievement.getPoints();

        return new AchievementResponse(
                achievement.getId(),
                achievement.getStudent().getName(),
                String.valueOf(achievement.getStudent().getId()),
                achievement.getEvent(),
                achievement.getCategory(),
                achievement.getTitle(),
                achievement.getDate(),
                achievement.getImage(),
                achievement.getStatus().name(),
                achievement.getAdminNote(),
                achievementPoints
        );
    }

    private int calculatePointsForCategory(String category) {
        if (category == null) return 10;

        return switch (category.trim().toLowerCase()) {
            case "technical" -> 20;
            case "leadership" -> 18;
            case "sports" -> 15;
            case "cultural" -> 12;
            case "volunteering" -> 10;
            default -> 10;
        };
    }

    private void recalculateStudentMetrics(Long studentId) {
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + studentId));

        int totalApprovedPoints = achievementRepository.findByStudentId(studentId)
                .stream()
                .filter(a -> a.getStatus() == AchievementStatus.APPROVED)
                .mapToInt(a -> a.getPoints() == null ? calculatePointsForCategory(a.getCategory()) : a.getPoints())
                .sum();

        student.setPoints(totalApprovedPoints);
        student.setTier(TierUtil.calculateTier(totalApprovedPoints));
        userRepository.save(student);
    }
}
