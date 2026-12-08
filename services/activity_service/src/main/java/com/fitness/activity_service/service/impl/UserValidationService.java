package com.fitness.activity_service.service.impl;

import com.fitness.activity_service.exception.UserServiceException;
import com.fitness.activity_service.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserValidationService {

    private final WebClient userServiceWebClient;

    public boolean validateUser(String userId) {

        try {
            ApiResponse<Boolean> response = userServiceWebClient.get()
                    .uri("/api/users/{userId}/validate", userId)
                    .retrieve()
                    .bodyToMono(new ParameterizedTypeReference<ApiResponse<Boolean>>() {})
                    .block();

            return response != null && Boolean.TRUE.equals(response.getData());

        } catch (WebClientResponseException.NotFound e) {

            return false;

        } catch (WebClientResponseException e) {

            log.error("User Service HTTP Status: {}", e.getStatusCode());
            log.error("User Service Response: {}", e.getResponseBodyAsString());

            throw new UserServiceException(
                    "User Service returned an error: " + e.getStatusCode()
            );

        } catch (Exception e) {

            log.error("Unexpected error while communicating with User Service", e);

            throw new UserServiceException(
                    "Unable to communicate with User Service"
            );
        }
    }
}