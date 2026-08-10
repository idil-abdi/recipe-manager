package com.example.recipe_manager.repositories;

import com.example.recipe_manager.models.Favourite;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FavouriteRepository extends JpaRepository<Favourite, Long> {
    List<Favourite> findByUserId(Long userId);
    Optional<Favourite> findByUserIdAndRecipeId(Long userId, Long recipeId);
}
