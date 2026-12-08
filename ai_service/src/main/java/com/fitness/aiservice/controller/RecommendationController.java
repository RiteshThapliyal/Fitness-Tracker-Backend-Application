package com.fitness.aiservice.controller;

import com.fitness.aiservice.dto.response.RecommendationResponse;
import com.fitness.aiservice.response.ApiResponse;
import com.fitness.aiservice.response.ApiResponseBuilder;
import com.fitness.aiservice.service.RecommendationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/recommendations")
@RequiredArgsConstructor
public class RecommendationController {

    private final RecommendationService recommendationService;

    @GetMapping("/user/{userId}")
    public ResponseEntity<ApiResponse<List<RecommendationResponse>>> getUserRecommendation (@PathVariable String userId)
    {
        List<RecommendationResponse> responses = recommendationService.getUserRecommendation(userId);

        ApiResponse<List<RecommendationResponse>> recommendation = ApiResponseBuilder.success(
                "Success",
                "Successfully Fetched Recommendation as per User",
                responses
        );

        return ResponseEntity.ok(recommendation);
    }

    @GetMapping("/activity/{activityId}")
    public ResponseEntity<ApiResponse<RecommendationResponse>> getActivityRecommendation (@PathVariable String activityId)
    {
        RecommendationResponse response = recommendationService.getActivityRecommendation(activityId);

        ApiResponse<RecommendationResponse> recommendationResponse = ApiResponseBuilder.success(
                "Success",
                "Successfully Fatched Recommendation as per Activity",
                response
        );

        return ResponseEntity.ok(recommendationResponse);
    }
}
