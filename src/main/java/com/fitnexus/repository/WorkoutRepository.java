package com.fitnexus.repository;

import com.fitnexus.model.Workout;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface WorkoutRepository extends JpaRepository<Workout, Long> {
    
    List<Workout> findByUserIdOrderByWorkoutDateDesc(Long userId);
    
    List<Workout> findByUserIdAndWorkoutDateBetweenOrderByWorkoutDateDesc(
            Long userId, LocalDateTime startDate, LocalDateTime endDate);
    
    @Query("SELECT w FROM Workout w WHERE w.user.id = :userId AND w.workoutDate >= :startDate ORDER BY w.workoutDate DESC")
    List<Workout> findRecentWorkoutsByUserId(@Param("userId") Long userId, @Param("startDate") LocalDateTime startDate);
    
    @Query("SELECT SUM(w.caloriesBurned) FROM Workout w WHERE w.user.id = :userId AND w.workoutDate >= :startDate")
    Integer sumCaloriesBurnedByUserIdAndDateRange(@Param("userId") Long userId, @Param("startDate") LocalDateTime startDate);
    
    @Query("SELECT COUNT(w) FROM Workout w WHERE w.user.id = :userId AND w.workoutDate >= :startDate")
    Long countWorkoutsByUserIdAndDateRange(@Param("userId") Long userId, @Param("startDate") LocalDateTime startDate);
    
    @Query("SELECT w.exerciseName, COUNT(w) as count, AVG(w.weight) as avgWeight, AVG(w.reps) as avgReps " +
           "FROM Workout w WHERE w.user.id = :userId GROUP BY w.exerciseName ORDER BY count DESC")
    List<Object[]> getExerciseStatsByUserId(@Param("userId") Long userId);
}
