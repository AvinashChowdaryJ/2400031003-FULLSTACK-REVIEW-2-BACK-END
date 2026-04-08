package com.fsad.achievementtracker.controller;

import com.fsad.achievementtracker.dto.AchievementDtos.*;
import com.fsad.achievementtracker.service.AchievementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/achievements")
@CrossOrigin(origins = "http://localhost:5173")
public class AchievementController {

    @Autowired
    private AchievementService achievementService;

    // CREATE - POST /api/achievements
    @PostMapping
    public ResponseEntity<AchievementResponse> createAchievement(@RequestBody CreateAchievementRequest request) {
        AchievementResponse response = achievementService.createAchievement(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // READ ALL - GET /api/achievements
    @GetMapping
    public ResponseEntity<List<AchievementResponse>> getAllAchievements() {
        List<AchievementResponse> achievements = achievementService.getAllAchievements();
        return ResponseEntity.ok(achievements);
    }

    // READ BY STUDENT - GET /api/achievements/student/{studentId}
    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<AchievementResponse>> getStudentAchievements(@PathVariable Long studentId) {
        List<AchievementResponse> achievements = achievementService.getAchievementsByStudent(studentId);
        return ResponseEntity.ok(achievements);
    }

    // READ PUBLIC - GET /api/achievements/public/{id}
    @GetMapping("/public/{id}")
    public ResponseEntity<AchievementResponse> getPublicAchievement(@PathVariable Long id) {
        AchievementResponse achievement = achievementService.getAchievementById(id);
        return ResponseEntity.ok(achievement);
    }

    // UPDATE STATUS - PATCH /api/achievements/{id}
    @PatchMapping("/{id}")
    public ResponseEntity<AchievementResponse> updateAchievementStatus(
            @PathVariable Long id,
            @RequestBody Map<String, Object> updates) {
        AchievementResponse response = achievementService.updateAchievementStatus(id, updates);
        return ResponseEntity.ok(response);
    }

    // DELETE - DELETE /api/achievements/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAchievement(@PathVariable Long id) {
        achievementService.deleteAchievement(id);
        return ResponseEntity.noContent().build();
    }
}
