package com.example.recipe_manager.services;

import com.example.recipe_manager.dtos.RecipeRequest;
import com.example.recipe_manager.models.Recipe;
import com.example.recipe_manager.models.User;
import com.example.recipe_manager.repositories.RecipeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RecipeService {
    private final RecipeRepository recipeRepository;

    public Recipe create(RecipeRequest req, User user) {
        Recipe recipe = Recipe.builder()
                .title(req.getTitle())
                .description(req.getDescription())
                .ingredient(req.getIngredient())
                .instruction(req.getInstruction())
                .cookingTime(req.getCookingTime())
                .imageUrl(req.getImageUrl())
                .createdAt(req.getCreatedAt())
                .user(user)
                .build();
        return recipeRepository.save(recipe);
    }

    public List<Recipe> getAll() {
        return recipeRepository.findAll();
    }

    public Recipe getById(Long id) {
        return recipeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Recipe not found"));
    }

    public Recipe update(Long id, RecipeRequest req) {
        Recipe recipe = getById(id);
        recipe.setTitle(req.getTitle());
        recipe.setDescription(req.getDescription());
        recipe.setIngredient(req.getIngredient());
        recipe.setInstruction(req.getInstruction());
        recipe.setImageUrl(req.getImageUrl());
        recipe.setCookingTime(req.getCookingTime());
        return recipeRepository.save(recipe);
    }

    public void delete(Long id) {
        recipeRepository.deleteById(id);
    }
}
