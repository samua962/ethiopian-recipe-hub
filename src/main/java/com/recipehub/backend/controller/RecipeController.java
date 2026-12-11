
package com.recipehub.backend.controller;

import com.recipehub.backend.dto.request.RecipeRequest;
import com.recipehub.backend.dto.response.RecipeResponse;
import com.recipehub.backend.service.RecipeService;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recipes")
public class RecipeController {

    private final RecipeService recipeService;

    public RecipeController(RecipeService recipeService) {
        this.recipeService = recipeService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RecipeResponse createRecipe(
            @Valid @RequestBody RecipeRequest request) {

        return recipeService.createRecipe(request);
    }

   //   @GetMapping
  //    public List<RecipeResponse> getAllRecipes() {
 //        return recipeService.getAllRecipes();
//    }
//@GetMapping
//public Page<RecipeResponse> getAllRecipes(
//        @RequestParam(required = false) String keyword,
//        @PageableDefault(
//                size = 10,
//                sort = "createdAt",
//                direction = Sort.Direction.DESC
//        )
//        Pageable pageable
//) {
//    if (keyword == null || keyword.isBlank()) {
//        return recipeService.getAllRecipes(pageable);
//    }
//
//    return recipeService.searchRecipes(keyword.trim(), pageable);
//}

    @GetMapping("/{id}")
    public RecipeResponse getRecipeById(
            @PathVariable Long id) {

        return recipeService.getRecipeById(id);
    }

    @PutMapping("/{id}")
    public RecipeResponse updateRecipe(
            @PathVariable Long id,
            @Valid @RequestBody RecipeRequest request) {

        return recipeService.updateRecipe(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteRecipe(@PathVariable Long id) {
        recipeService.deleteRecipe(id);
    }

    @GetMapping
    public Page<RecipeResponse> getAllRecipes(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Long categoryId,
            @PageableDefault(
                    size = 10,
                    sort = "createdAt",
                    direction = Sort.Direction.DESC
            )
            Pageable pageable
    ) {
        if (keyword != null && !keyword.isBlank()) {
            if (categoryId != null) {
                return recipeService.searchRecipesByCategory(
                        keyword.trim(), categoryId, pageable
                );
            }

            return recipeService.searchRecipes(keyword.trim(), pageable);
        }

        if (categoryId != null) {
            return recipeService.getRecipesByCategory(categoryId, pageable);
        }

        return recipeService.getAllRecipes(pageable);
    }

}
