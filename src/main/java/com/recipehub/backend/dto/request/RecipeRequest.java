
package com.recipehub.backend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record RecipeRequest(

        @NotBlank(message = "Recipe title is required")
        @Size(max = 150, message = "Title cannot exceed 150 characters")
        String title,

        @NotBlank(message = "Recipe description is required")
        String description,

        @NotNull(message = "Preparation time is required")
        @Positive(message = "Preparation time must be positive")
        Integer preparationTime,

        @NotNull(message = "Cooking time is required")
        @Positive(message = "Cooking time must be positive")
        Integer cookingTime,

        @NotNull(message = "Category is required")
        Long categoryId

) {}
