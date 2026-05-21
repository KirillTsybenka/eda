package com.bank.auth.service;

import com.bank.auth.domain.User;
import com.bank.auth.domain.UserRepository;
import com.bank.auth.security.JwtService;
import com.bank.auth.web.ApiException;
import com.bank.common.UserRole;
import com.bank.common.dto.AuthResponse;
import com.bank.common.dto.LoginRequest;
import com.bank.common.dto.UserResponse;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new ApiException("UNAUTHORIZED", "Invalid email or password"));
        if (!passwordEncoder.matches(request.password(), user.getPasswordHash())) {
            throw new ApiException("UNAUTHORIZED", "Invalid email or password");
        }
        return buildAuthResponse(user);
    }

    public UserResponse getUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ApiException("NOT_FOUND", "User not found"));
        return new UserResponse(user.getId(), user.getEmail(), user.getRole().name());
    }

    private AuthResponse buildAuthResponse(User user) {
        String token = jwtService.generateToken(user.getId(), user.getEmail(), user.getRole());
        return new AuthResponse(token, jwtService.getExpirationSeconds(), user.getId(), user.getEmail());
    }
}
