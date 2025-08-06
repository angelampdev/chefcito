package com.chefcito.application.service;

import com.chefcito.domain.model.Favorite;
import com.chefcito.application.port.in.FavoriteUseCases;
import com.chefcito.domain.service.FavoriteService;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class FakeFavoriteQuery implements com.chefcito.application.port.out.FavoriteQuery {
    @Override
    public List<Favorite> getFavoritesByUser(String userId) {
        return List.of(new Favorite(userId, "r1"));
    }
    @Override
    public void saveFavorite(String userId, String recipeId) {
        // No-op for test
    }
}

public class FavoriteServiceTest {
    @Test
    void testGetFavoritesByUser() {
        FavoriteUseCases service = new FavoriteService(new FakeFavoriteQuery());
        List<Favorite> favorites = service.getFavoritesByUser("u1");
        assertEquals(1, favorites.size());
        assertEquals("u1", favorites.get(0).getUserId());
        assertEquals("r1", favorites.get(0).getRecipeId());
    }

    @Test
    void testSaveFavorite() {
        FavoriteService service = new FavoriteService(new FakeFavoriteQuery());
        service.saveFavorite("u2", "r2");
        // No exception means success; add more logic if FavoriteService stores state
    }
}
