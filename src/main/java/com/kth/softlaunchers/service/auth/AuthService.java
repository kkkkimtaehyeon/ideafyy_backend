package com.kth.softlaunchers.service.auth;

import com.kth.softlaunchers.dto.auth.LoginRequest;
import com.kth.softlaunchers.dto.auth.SignUpRequest;
import com.kth.softlaunchers.entity.user.User;
import com.kth.softlaunchers.repository.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@RequiredArgsConstructor
@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public Long registerUser(SignUpRequest request) {
        // 중복된 username 또는 email이 있는지 확인
        if (userRepository.existsByEmail(request.email())) {
            throw new IllegalArgumentException("Email is already in use.");
        }
        if (userRepository.existsByUsername(request.username())) {
            throw new IllegalArgumentException("Username is already taken.");
        }

        String passwordHash = passwordEncoder.encode(request.password());
        User user = User.builder()
                .username(request.username())
                .email(request.email())
                .password(passwordHash)
                .build();
        userRepository.save(user);
        return user.getId();
    }

    public void login(LoginRequest request) {
        User user = userRepository.findByEmail(request.email())
                .filter(u -> passwordEncoder.matches(request.password(), u.getPassword()))
                .orElseThrow(() -> new IllegalArgumentException("Invalid email or password."));


    }
}
