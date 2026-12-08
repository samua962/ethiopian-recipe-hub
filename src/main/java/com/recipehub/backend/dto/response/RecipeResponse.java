package com.recipehub.backend.dto.response;

import java.time.LocalDateTime;

public record RecipeResponse(
        Long id,
        String title,
        String description,
        Integer preparationTime,
        Integer cookingTime,
        LocalDateTime createdAt,
        Long categoryId,
        String categoryName
) {}