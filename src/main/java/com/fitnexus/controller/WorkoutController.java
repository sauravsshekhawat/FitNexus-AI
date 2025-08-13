package com.fitnexus.controller;

import com.fitnexus.dto.ApiResponse;
import com.fitnexus.dto.WorkoutRequest;
import com.fitnexus.dto.WorkoutResponse;
import com.fitnexus.service.WorkoutService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/workouts")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = "*")
public class WorkoutController {
    
    private final WorkoutService workoutService;
    
    @PostMapping
    public ResponseEntity<ApiResponse<WorkoutResponse>> createWorkout(
            @Valid @RequestBody WorkoutRequest request) {
        try {
            Long userId = getCurrentUserId();
            log.info("Creating workout for user: {}", userId);
            WorkoutResponse response = workoutService.createWorkout(request, userId);
            return ResponseEntity.ok(ApiResponse.success("Workout created successfully", response));
        } catch (Exception e) {
            log.error("Error creating workout: {}", e.getMessage());
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error("Failed to create workout: " + e.getMessage()));
        }
    }
    
    @GetMapping("/{workoutId}")
    public ResponseEntity<ApiResponse<WorkoutResponse>> getWorkout(@PathVariable Long workoutId) {
        try {
            Long userId = getCurrentUserId();
            log.info("Fetching workout {} for user: {}", workoutId, userId);
            WorkoutResponse response = workoutService.getWorkoutById(workoutId, userId);
            return ResponseEntity.ok(ApiResponse.success(response));
        } catch (Exception e) {
            log.error("Error fetching workout: {}", e.getMessage());
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error("Failed to fetch workout: " + e.getMessage()));
        }
    }
    
    @GetMapping
    public ResponseEntity<ApiResponse<List<WorkoutResponse>>> getUserWorkouts(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        try {
            Long userId = getCurrentUserId();
            log.info("Fetching workouts for user: {}", userId);
            
            List<WorkoutResponse> workouts;
            if (startDate != null && endDate != null) {
                workouts = workoutService.getUserWorkoutsByDateRange(userId, startDate, endDate);
            } else {
                workouts = workoutService.getUserWorkouts(userId);
            }
            
            return ResponseEntity.ok(ApiResponse.success(workouts));
        } catch (Exception e) {
            log.error("Error fetching workouts: {}", e.getMessage());
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error("Failed to fetch workouts: " + e.getMessage()));
        }
    }
    
    @PutMapping("/{workoutId}")
    public ResponseEntity<ApiResponse<WorkoutResponse>> updateWorkout(
            @PathVariable Long workoutId,
            @Valid @RequestBody WorkoutRequest request) {
        try {
            Long userId = getCurrentUserId();
            log.info("Updating workout {} for user: {}", workoutId, userId);
            WorkoutResponse response = workoutService.updateWorkout(workoutId, request, userId);
            return ResponseEntity.ok(ApiResponse.success("Workout updated successfully", response));
        } catch (Exception e) {
            log.error("Error updating workout: {}", e.getMessage());
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error("Failed to update workout: " + e.getMessage()));
        }
    }
    
    @DeleteMapping("/{workoutId}")
    public ResponseEntity<ApiResponse<Void>> deleteWorkout(@PathVariable Long workoutId) {
        try {
            Long userId = getCurrentUserId();
            log.info("Deleting workout {} for user: {}", workoutId, userId);
            workoutService.deleteWorkout(workoutId, userId);
            return ResponseEntity.ok(ApiResponse.success("Workout deleted successfully", null));
        } catch (Exception e) {
            log.error("Error deleting workout: {}", e.getMessage());
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error("Failed to delete workout: " + e.getMessage()));
        }
    }
    
    // Analytics endpoints
    @GetMapping("/analytics/calories")
    public ResponseEntity<ApiResponse<Integer>> getUserCaloriesBurned(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate) {
        try {
            Long userId = getCurrentUserId();
            log.info("Fetching calories burned for user: {} since {}", userId, startDate);
            Integer totalCalories = workoutService.getUserTotalCaloriesBurned(userId, startDate);
            return ResponseEntity.ok(ApiResponse.success(totalCalories != null ? totalCalories : 0));
        } catch (Exception e) {
            log.error("Error fetching calories burned: {}", e.getMessage());
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error("Failed to fetch calories burned: " + e.getMessage()));
        }
    }
    
    @GetMapping("/analytics/count")
    public ResponseEntity<ApiResponse<Long>> getUserWorkoutCount(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate) {
        try {
            Long userId = getCurrentUserId();
            log.info("Fetching workout count for user: {} since {}", userId, startDate);
            Long workoutCount = workoutService.getUserWorkoutCount(userId, startDate);
            return ResponseEntity.ok(ApiResponse.success(workoutCount != null ? workoutCount : 0L));
        } catch (Exception e) {
            log.error("Error fetching workout count: {}", e.getMessage());
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error("Failed to fetch workout count: " + e.getMessage()));
        }
    }
    
    @GetMapping("/analytics/exercises")
    public ResponseEntity<ApiResponse<List<Object[]>>> getUserExerciseStats() {
        try {
            Long userId = getCurrentUserId();
            log.info("Fetching exercise stats for user: {}", userId);
            List<Object[]> exerciseStats = workoutService.getUserExerciseStats(userId);
            return ResponseEntity.ok(ApiResponse.success(exerciseStats));
        } catch (Exception e) {
            log.error("Error fetching exercise stats: {}", e.getMessage());
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error("Failed to fetch exercise stats: " + e.getMessage()));
        }
    }
    
    private Long getCurrentUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.getPrincipal() instanceof com.fitnexus.model.User) {
            return ((com.fitnexus.model.User) authentication.getPrincipal()).getId();
        }
        throw new RuntimeException("User not authenticated");
    }
}
