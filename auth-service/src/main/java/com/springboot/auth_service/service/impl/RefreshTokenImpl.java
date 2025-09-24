package com.springboot.auth_service.service.impl;

import com.springboot.auth_service.client.UserServiceClient;
import com.springboot.auth_service.model.auth.dto.request.TokenRefreshRequest;
import com.springboot.auth_service.model.auth.dto.response.TokenResponse;
import com.springboot.auth_service.model.common.dto.CustomResponse;
import com.springboot.auth_service.service.RefreshTokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RefreshTokenImpl implements RefreshTokenService {
    private final UserServiceClient userServiceClient;

    @Override
    public CustomResponse<TokenResponse> refreshToken(TokenRefreshRequest tokenRefreshRequest) {
        return userServiceClient.refreshToken(tokenRefreshRequest);
    }
}
