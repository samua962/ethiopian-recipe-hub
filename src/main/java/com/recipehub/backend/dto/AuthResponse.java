package com.recipehub.backend.dto;

public record AuthResponse (
    Long id,
    String fullName,
    String email,
    String role
){}
