package com.springboot.auth_service.service;

import com.springboot.auth_service.model.auth.dto.request.TokenRefreshRequest;
import com.springboot.auth_service.model.auth.dto.response.TokenResponse;
import com.springboot.auth_service.model.common.dto.CustomResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestBody;

public interface RefreshTokenService {
    CustomResponse<TokenResponse> refreshToken(@RequestBody @Valid final TokenRefreshRequest tokenRefreshRequest);
}
