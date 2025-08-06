package com.chefcito.application.port.out;

import com.chefcito.domain.model.Favorite;
import java.util.List;

public interface FavoriteQuery {
    void saveFavorite(String userId, String recipeId);
    List<Favorite> getFavoritesByUser(String userId);
}
