package com.jitbjony.picthing_server.features.auth.service;

import org.springframework.security.core.userdetails.UserDetails;

public interface AuthenticationService {

    UserDetails authenticate(String email, String password);

    String generateAccessToken(UserDetails userDetails);

    // String generateRefreshToken(UserDetails userDetails);
    UserDetails validateToken(String token);
}
