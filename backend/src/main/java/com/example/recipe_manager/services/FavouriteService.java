package com.example.recipe_manager.services;

import com.example.recipe_manager.models.Favourite;
import com.example.recipe_manager.models.Recipe;
import com.example.recipe_manager.models.User;
import com.example.recipe_manager.repositories.FavouriteRepository;
import com.example.recipe_manager.repositories.RecipeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FavouriteService {
    private final FavouriteRepository favouriteRepository;
    private final RecipeRepository recipeRepository;

    public Favourite addFavourite(User user, Long recipeId) {
        favouriteRepository.findByUserIdAndRecipeId(user.getId(), recipeId)
                .ifPresent(f -> {
                    throw new RuntimeException("Already favourite");
                });
        Recipe recipe = recipeRepository.findById(recipeId)
                .orElseThrow(() -> new RuntimeException("Recipe not found"));
        Favourite favorite = Favourite.builder()
                .user(user)
                .recipe(recipe)
                .build();
        return favouriteRepository.save(favorite);
    }

    public List<Favourite> getFavourites(Long userId) {
        return favouriteRepository.findByUserId((userId));
    }

    public void removeFavourite(Long userId, Long recipeId) {
        Favourite favourite = favouriteRepository.findByUserIdAndRecipeId(userId, recipeId)
                .orElseThrow(() -> new RuntimeException("Favourite not found"));
        favouriteRepository.delete(favourite);
    }
}
