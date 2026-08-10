package com.example.recipe_manager.repositories;

import com.example.recipe_manager.models.Recipe;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RecipeRepository extends JpaRepository<Recipe, Long> {
}
