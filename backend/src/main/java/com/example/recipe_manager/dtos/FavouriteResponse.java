package com.example.recipe_manager.dtos;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter @Builder
public class FavouriteResponse {
    private Long id;
    private Long recipeId;
    private String title;
    private String description;
}
