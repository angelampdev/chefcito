package com.chefcito.domain.model;

import java.time.LocalDateTime;

public class Favorite {
    private String userId;
    private String recipeId;
    private LocalDateTime savedAt;

    public Favorite(String userId, String recipeId) {
        this.userId = userId;
        this.recipeId = recipeId;
        this.savedAt = LocalDateTime.now();
    }

    public String getUserId() {
        return userId;
    }
    public void setUserId(String userId) {
        this.userId = userId;
    }
    public String getRecipeId() {
        return recipeId;
    }
    public void setRecipeId(String recipeId) {
        this.recipeId = recipeId;
    }
    public LocalDateTime getSavedAt() {
        return savedAt;
    }
    public void updateSavedAt() {
        this.savedAt = LocalDateTime.now();
    }
    // Lógica de negocio: solo se puede guardar una receta favorita una vez por usuario
    public boolean isSameFavorite(String userId, String recipeId) {
        return this.userId.equals(userId) && this.recipeId.equals(recipeId);
    }
}