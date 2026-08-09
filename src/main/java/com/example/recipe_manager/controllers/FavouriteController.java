package com.example.recipe_manager.controllers;

import com.example.recipe_manager.dtos.FavouriteResponse;
import com.example.recipe_manager.models.Favourite;
import com.example.recipe_manager.models.User;
import com.example.recipe_manager.repositories.UserRepository;
import com.example.recipe_manager.services.FavouriteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/favourites")
@RequiredArgsConstructor
public class FavouriteController {
    private final FavouriteService favouriteService;
    private final UserRepository userRepository;

    @PostMapping("/{recipeId}")
    public ResponseEntity<FavouriteResponse> add(@PathVariable Long recipeId) {
        User user = userRepository.findAll().getFirst(); // TEMP: real user comes in Stage 8
        Favourite favourite = favouriteService.addFavourite(user, recipeId);
        return ResponseEntity.ok(toResponse(favourite));
    }

    @GetMapping
    public ResponseEntity<List<FavouriteResponse>> getAll() {
        User user = userRepository.findAll().getFirst(); // TEMP
        List<FavouriteResponse> favorites = favouriteService.getFavourites(user.getId())
                .stream().map(this::toResponse).toList();
        return ResponseEntity.ok(favorites);
    }

    @DeleteMapping("/{recipeId}")
    public ResponseEntity<Void> remove(@PathVariable Long recipeId) {
        User user = userRepository.findAll().getFirst(); // TEMP
        favouriteService.removeFavourite(user.getId(), recipeId);
        return ResponseEntity.noContent().build();
    }

    private FavouriteResponse toResponse(Favourite favorite) {
        return FavouriteResponse.builder()
                .id(favorite.getId())
                .recipeId(favorite.getRecipe().getId())
                .title(favorite.getRecipe().getTitle())
                .description(favorite.getRecipe().getDescription())
                .build();
    }

}
