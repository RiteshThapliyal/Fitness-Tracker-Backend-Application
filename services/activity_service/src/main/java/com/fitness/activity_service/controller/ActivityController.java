package com.fitness.activity_service.controller;

import com.fitness.activity_service.dto.request.ActivityRequest;
import com.fitness.activity_service.dto.response.ActivityResponse;
import com.fitness.activity_service.response.ApiResponse;
import com.fitness.activity_service.response.ApiResponseBuilder;
import com.fitness.activity_service.service.ActivityService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/activities")
@AllArgsConstructor
public class ActivityController {

    private final ActivityService activityService;

    @PostMapping
    public ResponseEntity<ApiResponse<ActivityResponse>> trackActivity (@Valid @RequestBody ActivityRequest request)
    {
        ActivityResponse response = activityService.trackActivity(request);

        ApiResponse<ActivityResponse> activityResponse = ApiResponseBuilder.success(
                "Success",
                "Successfully Inserted Activity Data",
                response
        );

        return ResponseEntity.ok(activityResponse);
    }
}
