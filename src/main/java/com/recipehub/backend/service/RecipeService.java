
package com.recipehub.backend.service;

import com.recipehub.backend.dto.request.RecipeRequest;
import com.recipehub.backend.dto.response.RecipeResponse;
import com.recipehub.backend.entity.Category;
import com.recipehub.backend.entity.Recipe;
import com.recipehub.backend.exception.ResourceNotFoundException;
import com.recipehub.backend.repository.CategoryRepository;
import com.recipehub.backend.repository.RecipeRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RecipeService {

    private final RecipeRepository recipeRepository;
    private final CategoryRepository categoryRepository;

    public RecipeService(
            RecipeRepository recipeRepository,
            CategoryRepository categoryRepository) {
        this.recipeRepository = recipeRepository;
        this.categoryRepository = categoryRepository;
    }

    @Transactional
    public RecipeResponse createRecipe(RecipeRequest request) {

        Category category = categoryRepository.findById(
                request.categoryId()
        ).orElseThrow(() ->
                new RuntimeException("Category not found")
        );

        Recipe recipe = new Recipe();
        recipe.setTitle(request.title());
        recipe.setDescription(request.description());
        recipe.setPreparationTime(request.preparationTime());
        recipe.setCookingTime(request.cookingTime());
        recipe.setCategory(category);

        Recipe saved = recipeRepository.save(recipe);

        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<RecipeResponse> getAllRecipes() {

        return recipeRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public RecipeResponse getRecipeById(Long id) {

        Recipe recipe = recipeRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Recipe not found")
                );

        return toResponse(recipe);
    }

    @Transactional
    public RecipeResponse updateRecipe(
            Long id,
            RecipeRequest request) {

        Recipe recipe = recipeRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Recipe not found")
                );

        Category category = categoryRepository.findById(
                request.categoryId()
        ).orElseThrow(() ->
                new RuntimeException("Category not found")
        );

        recipe.setTitle(request.title());
        recipe.setDescription(request.description());
        recipe.setPreparationTime(request.preparationTime());
        recipe.setCookingTime(request.cookingTime());
        recipe.setCategory(category);

        return toResponse(recipeRepository.save(recipe));
    }

    @Transactional
    public void deleteRecipe(Long id) {

        if (!recipeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Recipe not found");
        }

        recipeRepository.deleteById(id);
    }
    @Transactional(readOnly = true)
    public Page<RecipeResponse> getAllRecipes(Pageable pageable) {

        return recipeRepository.findAll(pageable)
                .map(this::toResponse);
    }
    @Transactional(readOnly = true)
    public Page<RecipeResponse> searchRecipes(
            String keyword,
            Pageable pageable
    ) {
        return recipeRepository
                .findByTitleContainingIgnoreCase(keyword, pageable)
                .map(this::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<RecipeResponse> getRecipesByCategory(
            Long categoryId,
            Pageable pageable
    ) {
        return recipeRepository
                .findByCategoryId(categoryId, pageable)
                .map(this::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<RecipeResponse> searchRecipesByCategory(
            String keyword,
            Long categoryId,
            Pageable pageable
    ) {
        return recipeRepository
                .findByTitleContainingIgnoreCaseAndCategoryId(
                        keyword, categoryId, pageable
                )
                .map(this::toResponse);
    }

    private RecipeResponse toResponse(Recipe recipe) {

        return new RecipeResponse(
                recipe.getId(),
                recipe.getTitle(),
                recipe.getDescription(),
                recipe.getPreparationTime(),
                recipe.getCookingTime(),
                recipe.getCreatedAt(),
                recipe.getCategory().getId(),
                recipe.getCategory().getName()
        );
    }
}
