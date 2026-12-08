package com.recipehub.backend.dto.response;

public record CategoryResponse(
        Long id,
        String name,
        String description,
        long recipeCount
) {}