package com.Patient_service.client;

import com.Patient_service.dto.UserResponse;
import com.Patient_service.exception.ServiceUnavailableException;
import org.springframework.stereotype.Component;

@Component
public class UserFeignClientFallback implements UserServiceClient {

    @Override
    public UserResponse getUserById(Long id) {
        throw new ServiceUnavailableException("USER-SERVICE is unavailable");
    }

    @Override
    public void deleteUserById(Long id) {
        throw new ServiceUnavailableException("USER-SERVICE is unavailable");
    }
}
