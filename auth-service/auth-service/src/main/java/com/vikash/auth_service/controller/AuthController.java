package com.vikash.auth_service.controller;

import com.vikash.auth_service.dto.LoginRequest;
import com.vikash.auth_service.dto.RegisterRequest;
import com.vikash.auth_service.dto.UserInfoResponse;
import com.vikash.auth_service.security.JwtService;
import com.vikash.auth_service.service.AuthService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;
    private final JwtService jwtService;

    public AuthController(AuthService authService, JwtService jwtService) {
        this.authService = authService;
        this.jwtService = jwtService;
    }

    @PostMapping("/register")
    public String register(@Valid @RequestBody RegisterRequest request) {

        log.info("Registration request received for email: {}", request.getEmail());

        return authService.register(request);
    }

    @PostMapping("/login")
    public String login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }


    @GetMapping("/me")
    public UserInfoResponse me(
            Authentication authentication,
            @RequestHeader("Authorization")
            String authHeader) {

        String token = authHeader.substring(7);

        return new UserInfoResponse(
                authentication.getName(),
                jwtService.extractRole(token)
        );
    }

    @PreAuthorize("hasRole('ORGANIZER')")
    @GetMapping("/organizer")
    public String organizerOnly() {
        return "Welcome Organizer";
    }


}