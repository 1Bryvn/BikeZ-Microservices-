package com.springboot.auth_service.service;

import com.springboot.auth_service.model.auth.dto.request.LoginRequest;
import com.springboot.auth_service.model.auth.dto.response.TokenResponse;
import com.springboot.auth_service.model.common.dto.CustomResponse;

public interface UserLoginService {
    CustomResponse<TokenResponse> login(final LoginRequest loginRequest);
}
