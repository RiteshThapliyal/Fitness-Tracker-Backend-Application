package com.fitness.activity_service.service;

import com.fitness.activity_service.dto.request.ActivityRequest;
import com.fitness.activity_service.dto.response.ActivityResponse;

public interface ActivityService {
    ActivityResponse trackActivity(ActivityRequest request);
}
