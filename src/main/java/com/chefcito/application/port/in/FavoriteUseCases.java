package com.chefcito.application.port.in;

import com.chefcito.domain.model.Favorite;
import java.util.List;

public interface FavoriteUseCases {
    void saveFavorite(String userId, String recipeId);
    List<Favorite> getFavoritesByUser(String userId);
}
