package com.recipehub.backend.repository;

import com.recipehub.backend.entity.Recipe;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import  org.springframework.data.jpa.repository.JpaRepository;

public interface RecipeRepository extends JpaRepository<Recipe, Long>{
    Page<Recipe> findByTitleContainingIgnoreCase(
            String keyword,
            Pageable pageable
    );
    Page<Recipe> findByCategoryId(
            Long categoryId,
            Pageable pageable
    );
    Page<Recipe> findByTitleContainingIgnoreCaseAndCategoryId(
            String keyword,
            Long categoryId,
            Pageable pageable
    );
}


