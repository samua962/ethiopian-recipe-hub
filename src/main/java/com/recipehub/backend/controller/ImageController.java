
package com.recipehub.backend.controller;

import com.recipehub.backend.dto.ImageUploadResponse;
import com.recipehub.backend.service.ImageService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/images")
public class ImageController {

    private final ImageService imageService;

    public ImageController(ImageService imageService) {
        this.imageService = imageService;
    }

    @PostMapping("/upload")
    @ResponseStatus(HttpStatus.CREATED)
    public ImageUploadResponse uploadImage(
            @RequestParam("file") MultipartFile file
    ) throws IOException {

        return imageService.uploadImage(file);
    }
}
