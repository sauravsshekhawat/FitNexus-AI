package com.fitnexus.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WorkoutRequest {
    
    @NotBlank(message = "Exercise name is required")
    private String exerciseName;
    
    @NotNull(message = "Sets are required")
    @Min(value = 1, message = "Sets must be at least 1")
    private Integer sets;
    
    @NotNull(message = "Reps are required")
    @Min(value = 1, message = "Reps must be at least 1")
    private Integer reps;
    
    @NotNull(message = "Weight is required")
    @Min(value = 0, message = "Weight must be non-negative")
    private Double weight;
    
    @NotNull(message = "Duration is required")
    @Min(value = 1, message = "Duration must be at least 1 second")
    private Integer durationSeconds;
    
    @NotNull(message = "Calories burned are required")
    @Min(value = 0, message = "Calories burned must be non-negative")
    private Integer caloriesBurned;
    
    private LocalDateTime workoutDate;
}
