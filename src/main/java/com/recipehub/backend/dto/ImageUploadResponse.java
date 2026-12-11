package com.recipehub.backend.dto;

public record ImageUploadResponse(
        String imageUrl,
        String publicId
) {
}