package com.recipehub.backend.dto;

public record LoginResponse (
    String accessToken,
    String tokenType,
    long expiresIn
){}
