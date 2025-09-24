package com.springboot.auth_service.service.impl;

import com.springboot.auth_service.client.UserServiceClient;
import com.springboot.auth_service.model.auth.User;
import com.springboot.auth_service.model.auth.dto.request.RegisterRequest;
import com.springboot.auth_service.service.RegisterService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RegisterServiceImpl implements RegisterService {
    private final UserServiceClient userServiceClient;

    @Override
    public User registerUser(RegisterRequest registerRequest) {
        return userServiceClient.register(registerRequest).getBody();
    }
}
