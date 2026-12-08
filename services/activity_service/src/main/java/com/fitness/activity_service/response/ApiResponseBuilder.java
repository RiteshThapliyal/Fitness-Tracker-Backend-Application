package com.fitness.activity_service.response;

public final class ApiResponseBuilder {
    private ApiResponseBuilder() {};

    public static <T> ApiResponse<T> success (String status, String message, T data)
    {
        return ApiResponse.<T>builder()
                .status(status)
                .message(message)
                .data(data)
                .build();
    }

    public static ApiResponse<Void> success (String status, String message)
    {
        return ApiResponse.<Void>builder()
                .status(status)
                .message(message)
                .data(null)
                .build();
    }

    public static <T> ApiResponse<T> failure (String status, String message, T data)
    {
        return ApiResponse.<T>builder()
                .status(status)
                .message(message)
                .data(data)
                .build();
    }

    public static ApiResponse<Void> failure (String status, String message)
    {
        return ApiResponse.<Void>builder()
                .status(status)
                .message(message)
                .data(null)
                .build();
    }
}
