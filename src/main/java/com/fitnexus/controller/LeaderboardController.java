package com.fitnexus.controller;

import com.fitnexus.dto.ApiResponse;
import com.fitnexus.model.User;
import com.fitnexus.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;
import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/leaderboard")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = "*")
public class LeaderboardController {
    
    private final UserService userService;
    
    @GetMapping
    public ResponseEntity<ApiResponse<List<LeaderboardEntry>>> getLeaderboard() {
        try {
            log.info("Fetching leaderboard");
            List<User> users = userService.getLeaderboard();
            
            List<LeaderboardEntry> leaderboard = users.stream()
                    .map(user -> LeaderboardEntry.builder()
                            .rank(0) // Will be set below
                            .userId(user.getId())
                            .username(user.getUsername())
                            .firstName(user.getFirstName())
                            .lastName(user.getLastName())
                            .totalCaloriesBurned(user.getTotalCaloriesBurned())
                            .build())
                    .collect(Collectors.toList());
            
            // Set ranks
            for (int i = 0; i < leaderboard.size(); i++) {
                leaderboard.get(i).setRank(i + 1);
            }
            
            return ResponseEntity.ok(ApiResponse.success(leaderboard));
        } catch (Exception e) {
            log.error("Error fetching leaderboard: {}", e.getMessage());
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error("Failed to fetch leaderboard: " + e.getMessage()));
        }
    }
    
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class LeaderboardEntry {
        private Integer rank;
        private Long userId;
        private String username;
        private String firstName;
        private String lastName;
        private Integer totalCaloriesBurned;
    }
}
