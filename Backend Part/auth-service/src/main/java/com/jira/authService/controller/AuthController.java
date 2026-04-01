package com.jira.authService.controller;

import com.jira.authService.dto.AuthResponse;
import com.jira.authService.dto.LoginRequest;
import com.jira.authService.dto.LoginResponse;
import com.jira.authService.dto.RegisterRequest;
import com.jira.authService.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private AuthService authService;

@PostMapping("/register")
    public ResponseEntity<AuthResponse> registerHandle(@Valid @RequestBody RegisterRequest registerRequest) {
        return new ResponseEntity<>(authService.register(registerRequest), HttpStatus.ACCEPTED);
    }
@PostMapping("/login")
    public ResponseEntity<LoginResponse> loginHandle(@Valid @RequestBody LoginRequest loginRequest) {
    return new ResponseEntity<>(authService.login(loginRequest), HttpStatus.ACCEPTED);
}
}
