package com.fitness.activity_service.dto.request;

import com.fitness.activity_service.enums.ActivityType;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Map;

@Data
public class ActivityRequest {

    @NotBlank(message = "User ID is required")
    private String userId;

    @NotNull(message = "Activity type is required")
    private ActivityType type;

    @NotNull(message = "Duration is required")
    @Positive(message = "Duration must be greater than zero")
    private Integer duration;

    @NotNull(message = "Calories burned is required")
    @PositiveOrZero(message = "Calories burned cannot be negative")
    private Integer caloriesBurned;

    @NotNull(message = "Activity start time is required")
    @PastOrPresent(message = "Activity start time cannot be in the future")
    private LocalDateTime startTime;

    private Map<String, Object> additionalMetrics;
}
