package com.bank.auth.web;

import com.bank.auth.service.AuthService;
import com.bank.common.InternalHeaders;
import com.bank.common.dto.AuthResponse;
import com.bank.common.dto.LoginRequest;
import com.bank.common.dto.UserResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }

    @GetMapping("/me")
    public UserResponse me(@RequestHeader(InternalHeaders.USER_ID) Long userId) {
        return authService.getUser(userId);
    }
}
