package com.sahayai.service;

import com.sahayai.dto.AuthResponse;
import com.sahayai.dto.LoginRequest;
import com.sahayai.dto.RegisterRequest;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);
}