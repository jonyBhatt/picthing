package com.jitbjony.picthing_server.features.auth.domain.dtos;

public record LoginRequest(
        String email,
        String password) {

}
