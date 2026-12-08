package com.fitness.user_service.service;

import com.fitness.user_service.dto.request.UserRequest;
import com.fitness.user_service.dto.response.UserResponse;

public interface UserService {
    UserResponse register (UserRequest userRequest);

    Boolean existByUserId(String userId);
}
