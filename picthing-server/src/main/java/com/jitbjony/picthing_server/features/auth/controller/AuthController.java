package com.jitbjony.picthing_server.features.auth.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jitbjony.picthing_server.features.auth.domain.dtos.AuthResponse;
import com.jitbjony.picthing_server.features.auth.domain.dtos.LoginRequest;
import com.jitbjony.picthing_server.features.auth.service.AuthenticationService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthenticationService authenticationService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest loginRequest) {
        // Implementation for login logic
        UserDetails userDetails = authenticationService.authenticate(
                loginRequest.email(),
                loginRequest.password());

        String accessToken = authenticationService.generateAccessToken(userDetails);
        AuthResponse authResponse = AuthResponse.builder()
                .accessToken(accessToken)
                .accessTokenExpiresIn(36000)
                .build();
        return ResponseEntity.ok(authResponse);

    }
}
