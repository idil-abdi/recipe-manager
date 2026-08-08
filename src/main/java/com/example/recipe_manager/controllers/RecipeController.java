package com.example.recipe_manager.controllers;

import com.example.recipe_manager.dtos.RecipeRequest;
import com.example.recipe_manager.models.Recipe;
import com.example.recipe_manager.models.User;
import com.example.recipe_manager.repositories.UserRepository;
import com.example.recipe_manager.services.RecipeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recipes")
@RequiredArgsConstructor
public class RecipeController {
    private final RecipeService recipeService;
    private final UserRepository userRepository;

    @PostMapping
    public ResponseEntity<Recipe> create(@RequestBody RecipeRequest req) {
        User owner = userRepository.findAll().getFirst();
        return ResponseEntity.ok(recipeService.create(req, owner));
    }

    @GetMapping
    public ResponseEntity<List<Recipe>> getAll() {
        return ResponseEntity.ok(recipeService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Recipe> getOne(@PathVariable Long id) {
        return ResponseEntity.ok(recipeService.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Recipe> update(@PathVariable Long id, @RequestBody RecipeRequest req) {
        return ResponseEntity.ok(recipeService.update(id, req));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        recipeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
