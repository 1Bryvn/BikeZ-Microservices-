package com.springboot.auth_service.service;

import com.springboot.auth_service.model.auth.User;
import com.springboot.auth_service.model.auth.dto.request.RegisterRequest;

public interface RegisterService {
    User registerUser(final RegisterRequest registerRequest);
}
