package com.jira.authService.service;

import com.jira.authService.config.JwtUtil;
import com.jira.authService.dto.AuthResponse;
import com.jira.authService.dto.LoginRequest;
import com.jira.authService.dto.LoginResponse;
import com.jira.authService.dto.RegisterRequest;
import com.jira.authService.entity.Role;
import com.jira.authService.entity.User;
import com.jira.authService.exception.BadRequestException;
import com.jira.authService.exception.UserNotFoundException;
import com.jira.authService.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService{

    private final   UserRepository userRepository;

    private final JwtUtil jwtUtil;

    private final   PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;

    @Override
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new BadRequestException("Email already registered");
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole() != null ? request.getRole() : Role.USER);
        user.setDesignation(request.getDesignation());
        user.setDepartment(request.getDepartment());
        user.setIsActive(true);
        user.setCreatedAt(LocalDateTime.now());

        userRepository.save(user);

        return new AuthResponse(
                "User registered successfully",
                user.getEmail(),
                user.getRole().name()
        );
    }

    @Override
    public LoginResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );
        // Fetch user
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        // Generate token
        String token = jwtUtil.generateToken(user.getEmail());

        // Return structured response
        return LoginResponse.builder()
                .token(token)
                .email(user.getEmail())
                .role(user.getRole().name())
                .message("Login successful")
                .build();
    }
}
