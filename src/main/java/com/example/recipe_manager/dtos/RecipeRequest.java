package com.example.recipe_manager.dtos;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter @Setter
public class RecipeRequest {
    private String title;
    private String description;
    private List<String> ingredient;
    private List<String> instruction;
    private Integer cookingTime;
    private String imageUrl;
    private LocalDateTime createdAt;
}
