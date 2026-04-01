package com.jira.authService.service;

import com.jira.authService.dto.AuthResponse;
import com.jira.authService.dto.LoginRequest;
import com.jira.authService.dto.LoginResponse;
import com.jira.authService.dto.RegisterRequest;

public interface AuthService {
    public AuthResponse register(RegisterRequest request);
    public LoginResponse login(LoginRequest request);
}
