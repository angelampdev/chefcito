package com.chefcito.infrastructure.web;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.chefcito.application.port.in.FavoriteUseCases;
import com.chefcito.domain.model.Favorite;
import java.util.List;

@RestController
@RequestMapping("/favorites")
public class FavoriteController {
    private final FavoriteUseCases favoriteUseCases;

    @Autowired
    public FavoriteController(FavoriteUseCases favoriteUseCases) {
        this.favoriteUseCases = favoriteUseCases;
    }

    @PostMapping
    public void saveFavorite(@RequestBody FavoriteRequest request) {
        favoriteUseCases.saveFavorite(request.getUserId(), request.getRecipeId());
    }

    @GetMapping
    public List<Favorite> getFavorites(@RequestParam(name = "userId") String userId) {
        return favoriteUseCases.getFavoritesByUser(userId);
    }

  public static class FavoriteRequest {
    private String userId;
    private String recipeId;

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
    public String getRecipeId() { return recipeId; }
    public void setRecipeId(String recipeId) { this.recipeId = recipeId; }
}
}
