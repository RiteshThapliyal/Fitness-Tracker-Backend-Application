package com.fitness.user_service.service.impl;

import com.fitness.user_service.dto.request.UserRequest;
import com.fitness.user_service.dto.response.UserResponse;
import com.fitness.user_service.entity.User;
import com.fitness.user_service.exception.EmailAlreadyExistsException;
import com.fitness.user_service.repository.UserRepository;
import com.fitness.user_service.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public UserResponse register (UserRequest userRequest)
    {
        if (userRepository.existsByEmail(userRequest.getEmail()))
        {
            throw new EmailAlreadyExistsException("Email already exists");
        }

        User user = mapToUser(userRequest);

        User savedUser = userRepository.save(user);

        return mapToResponse(savedUser);
    }

    private User mapToUser(UserRequest request)
    {
        User user = new User();

        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());

        return user;
    }

    private UserResponse mapToResponse(User user)
    {
        return UserResponse.builder()
                .id(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .build();
    }

    // Method for User Id
    public Boolean existByUserId(String userId)
    {
        return userRepository.existsById(userId);
    }
}
