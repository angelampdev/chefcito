package com.chefcito.domain.service;

import com.chefcito.application.port.in.FavoriteUseCases;
import com.chefcito.application.port.out.FavoriteQuery;
import com.chefcito.domain.model.Favorite;
import java.util.List;


public class FavoriteService implements FavoriteUseCases {
    private final FavoriteQuery favoriteQuery;

    public FavoriteService(FavoriteQuery favoriteQuery) {
        this.favoriteQuery = favoriteQuery;
    }

    @Override
    public void saveFavorite(String userId, String recipeId) {
        favoriteQuery.saveFavorite(userId, recipeId);
    }

    @Override
    public List<Favorite> getFavoritesByUser(String userId) {
        return favoriteQuery.getFavoritesByUser(userId);
    }
}
