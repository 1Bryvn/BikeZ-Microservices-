package com.springboot.auth_service.service.impl;

import com.springboot.auth_service.client.UserServiceClient;
import com.springboot.auth_service.model.auth.dto.request.TokenInvalidateRequest;
import com.springboot.auth_service.model.common.dto.CustomResponse;
import com.springboot.auth_service.service.LogoutService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LogoutServiceImpl implements LogoutService {
    private final UserServiceClient userServiceClient;

    @Override
    public CustomResponse<Void> logout(TokenInvalidateRequest tokenInvalidateRequest) {
        return userServiceClient.logout(tokenInvalidateRequest);
    }
}
