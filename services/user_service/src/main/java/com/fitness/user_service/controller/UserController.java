package com.fitness.user_service.controller;

import com.fitness.user_service.dto.request.UserRequest;
import com.fitness.user_service.dto.response.UserResponse;
import com.fitness.user_service.response.ApiResponse;
import com.fitness.user_service.response.ApiResponseBuilder;
import com.fitness.user_service.service.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@AllArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UserResponse>> register (@Valid @RequestBody UserRequest request)
    {
        UserResponse response = userService.register(request);

        ApiResponse<UserResponse> registerResponse = ApiResponseBuilder.success(
                "Success",
                "User Registered Successfully",
                response
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(registerResponse);
    }

    @GetMapping("/{userId}/validate")
    public ResponseEntity<ApiResponse<Boolean>> validateUser(@PathVariable String userId) {

        Boolean result = userService.existByUserId(userId);

        if (Boolean.TRUE.equals(result)) {

            ApiResponse<Boolean> response = ApiResponseBuilder.success(
                    "Success",
                    "User ID Successfully Validated",
                    true
            );

            return ResponseEntity.ok(response);
        }

        ApiResponse<Boolean> response = ApiResponseBuilder.failure(
                "Error",
                "User ID Not Found",
                false
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }
}
