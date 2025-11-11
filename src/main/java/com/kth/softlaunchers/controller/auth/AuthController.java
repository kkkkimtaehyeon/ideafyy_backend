package com.kth.softlaunchers.controller.auth;

import com.kth.softlaunchers.dto.auth.LoginRequest;
import com.kth.softlaunchers.dto.auth.SignUpRequest;
import com.kth.softlaunchers.service.auth.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RequestMapping("/api/auth")
@RestController
public class AuthController {
    private final AuthService authService;

    @PostMapping(value = "/signUp")
    public ResponseEntity<?> signup(@Valid @RequestBody SignUpRequest request) {
        Long userId = authService.registerUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(userId);
    }
}
