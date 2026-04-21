package com.jitbjony.picthing_server.features.auth.domain.dtos;

import lombok.Builder;

@Builder
public record AuthResponse(
        String accessToken,
        // String refreshToken,
        long accessTokenExpiresIn) {

}
