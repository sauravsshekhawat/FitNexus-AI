package com.fitnexus.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WorkoutResponse {
    
    private Long id;
    private String exerciseName;
    private Integer sets;
    private Integer reps;
    private Double weight;
    private Integer durationSeconds;
    private Integer caloriesBurned;
    private LocalDateTime workoutDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private UserSummary user;
    
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class UserSummary {
        private Long id;
        private String username;
        private String firstName;
        private String lastName;
    }
}
