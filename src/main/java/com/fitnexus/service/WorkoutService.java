package com.fitnexus.service;

import com.fitnexus.dto.WorkoutRequest;
import com.fitnexus.dto.WorkoutResponse;
import com.fitnexus.model.User;
import com.fitnexus.model.Workout;
import com.fitnexus.repository.WorkoutRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class WorkoutService {
    
    private final WorkoutRepository workoutRepository;
    private final UserService userService;
    
    @Transactional
    public WorkoutResponse createWorkout(WorkoutRequest request, Long userId) {
        User user = userService.getUserById(userId);
        
        Workout workout = Workout.builder()
                .exerciseName(request.getExerciseName())
                .sets(request.getSets())
                .reps(request.getReps())
                .weight(request.getWeight())
                .durationSeconds(request.getDurationSeconds())
                .caloriesBurned(request.getCaloriesBurned())
                .workoutDate(request.getWorkoutDate() != null ? request.getWorkoutDate() : LocalDateTime.now())
                .user(user)
                .build();
        
        Workout savedWorkout = workoutRepository.save(workout);
        
        // Update user's total calories burned
        userService.updateUserCalories(userId, request.getCaloriesBurned());
        
        return mapToWorkoutResponse(savedWorkout);
    }
    
    public WorkoutResponse getWorkoutById(Long workoutId, Long userId) {
        Workout workout = workoutRepository.findById(workoutId)
                .orElseThrow(() -> new RuntimeException("Workout not found with id: " + workoutId));
        
        // Ensure user can only access their own workouts
        if (!workout.getUser().getId().equals(userId)) {
            throw new RuntimeException("Access denied");
        }
        
        return mapToWorkoutResponse(workout);
    }
    
    public List<WorkoutResponse> getUserWorkouts(Long userId) {
        List<Workout> workouts = workoutRepository.findByUserIdOrderByWorkoutDateDesc(userId);
        return workouts.stream()
                .map(this::mapToWorkoutResponse)
                .collect(Collectors.toList());
    }
    
    public List<WorkoutResponse> getUserWorkoutsByDateRange(Long userId, LocalDateTime startDate, LocalDateTime endDate) {
        List<Workout> workouts = workoutRepository.findByUserIdAndWorkoutDateBetweenOrderByWorkoutDateDesc(userId, startDate, endDate);
        return workouts.stream()
                .map(this::mapToWorkoutResponse)
                .collect(Collectors.toList());
    }
    
    @Transactional
    public WorkoutResponse updateWorkout(Long workoutId, WorkoutRequest request, Long userId) {
        Workout workout = workoutRepository.findById(workoutId)
                .orElseThrow(() -> new RuntimeException("Workout not found with id: " + workoutId));
        
        // Ensure user can only update their own workouts
        if (!workout.getUser().getId().equals(userId)) {
            throw new RuntimeException("Access denied");
        }
        
        // Calculate calories difference for user update
        int caloriesDifference = request.getCaloriesBurned() - workout.getCaloriesBurned();
        
        // Update workout
        workout.setExerciseName(request.getExerciseName());
        workout.setSets(request.getSets());
        workout.setReps(request.getReps());
        workout.setWeight(request.getWeight());
        workout.setDurationSeconds(request.getDurationSeconds());
        workout.setCaloriesBurned(request.getCaloriesBurned());
        if (request.getWorkoutDate() != null) {
            workout.setWorkoutDate(request.getWorkoutDate());
        }
        
        Workout updatedWorkout = workoutRepository.save(workout);
        
        // Update user's total calories burned if there's a difference
        if (caloriesDifference != 0) {
            userService.updateUserCalories(userId, caloriesDifference);
        }
        
        return mapToWorkoutResponse(updatedWorkout);
    }
    
    @Transactional
    public void deleteWorkout(Long workoutId, Long userId) {
        Workout workout = workoutRepository.findById(workoutId)
                .orElseThrow(() -> new RuntimeException("Workout not found with id: " + workoutId));
        
        // Ensure user can only delete their own workouts
        if (!workout.getUser().getId().equals(userId)) {
            throw new RuntimeException("Access denied");
        }
        
        // Update user's total calories burned
        userService.updateUserCalories(userId, -workout.getCaloriesBurned());
        
        workoutRepository.delete(workout);
    }
    
    // Analytics methods
    public Integer getUserTotalCaloriesBurned(Long userId, LocalDateTime startDate) {
        return workoutRepository.sumCaloriesBurnedByUserIdAndDateRange(userId, startDate);
    }
    
    public Long getUserWorkoutCount(Long userId, LocalDateTime startDate) {
        return workoutRepository.countWorkoutsByUserIdAndDateRange(userId, startDate);
    }
    
    public List<Object[]> getUserExerciseStats(Long userId) {
        return workoutRepository.getExerciseStatsByUserId(userId);
    }
    
    private WorkoutResponse mapToWorkoutResponse(Workout workout) {
        return WorkoutResponse.builder()
                .id(workout.getId())
                .exerciseName(workout.getExerciseName())
                .sets(workout.getSets())
                .reps(workout.getReps())
                .weight(workout.getWeight())
                .durationSeconds(workout.getDurationSeconds())
                .caloriesBurned(workout.getCaloriesBurned())
                .workoutDate(workout.getWorkoutDate())
                .createdAt(workout.getCreatedAt())
                .updatedAt(workout.getUpdatedAt())
                .user(WorkoutResponse.UserSummary.builder()
                        .id(workout.getUser().getId())
                        .username(workout.getUser().getUsername())
                        .firstName(workout.getUser().getFirstName())
                        .lastName(workout.getUser().getLastName())
                        .build())
                .build();
    }
}
