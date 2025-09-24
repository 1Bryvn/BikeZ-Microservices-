package com.springboot.auth_service.service;

import com.springboot.auth_service.model.auth.dto.request.TokenInvalidateRequest;
import com.springboot.auth_service.model.common.dto.CustomResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestBody;

public interface LogoutService {
    CustomResponse<Void> logout(@RequestBody @Valid final TokenInvalidateRequest tokenInvalidateRequest);
}
