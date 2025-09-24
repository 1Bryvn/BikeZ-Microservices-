package com.springboot.auth_service.service.impl;

import com.springboot.auth_service.client.UserServiceClient;
import com.springboot.auth_service.model.auth.dto.request.LoginRequest;
import com.springboot.auth_service.model.auth.dto.response.TokenResponse;
import com.springboot.auth_service.model.common.dto.CustomResponse;
import com.springboot.auth_service.service.UserLoginService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserLoginServiceImpl implements UserLoginService {
    private final UserServiceClient userServiceClient;


    @Override
    public CustomResponse<TokenResponse> login(LoginRequest loginRequest) {
        return userServiceClient.loginUser(loginRequest);
    }

}
