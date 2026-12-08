package com.fitness.aiservice.service.impl;

import com.fitness.aiservice.dto.response.RecommendationResponse;
import com.fitness.aiservice.repository.RecommendationRepository;
import com.fitness.aiservice.service.RecommendationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RecommendationServiceImpl implements RecommendationService {

    private final RecommendationRepository recommendationRepository;

    @Override
    public List<RecommendationResponse> getUserRecommendation (String userId) {
        return null;
    }

    @Override
    public RecommendationResponse getActivityRecommendation (String activityId)
    {
        return null;
    }
}
