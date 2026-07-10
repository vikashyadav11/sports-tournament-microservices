package com.vikash.auth_service.service;

import com.vikash.auth_service.dto.LoginRequest;
import com.vikash.auth_service.dto.RegisterRequest;
import com.vikash.auth_service.entity.User;
import com.vikash.auth_service.exception.BadRequestException;
import com.vikash.auth_service.exception.ResourceNotFoundException;
import com.vikash.auth_service.repository.UserRepository;
import com.vikash.auth_service.security.JwtService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class AuthService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository,
                       BCryptPasswordEncoder passwordEncoder, JwtService jwtService) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public String register(RegisterRequest request) {

        log.info("Registering user: {}", request.getEmail());

        if (userRepository.existsByEmail(request.getEmail())) {
            log.warn("Registration failed. Email already exists: {}", request.getEmail());
            throw new BadRequestException("Email already exists");
        }

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(request.getRole())
                .build();

        userRepository.save(user);

        log.info("User registered successfully: {}", user.getEmail());

        return "User Registered Successfully";
    }

    public String login(LoginRequest request) {

        log.info("Login attempt for email: {}", request.getEmail());

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> {
                    log.warn("Login failed. User not found: {}", request.getEmail());
                    return new ResourceNotFoundException("User not found");
                });

        boolean matches =
                passwordEncoder.matches(
                        request.getPassword(),
                        user.getPassword()
                );

        if(!matches){
            log.warn("Login failed. Invalid password for email: {}", request.getEmail());
            throw new BadRequestException("Invalid password");
        }

        log.info("User logged in successfully: {}", user.getEmail());
        return jwtService.generateToken(
                user.getEmail(),
                user.getRole().name()
        );
    }
}