package com.chefcito.domain.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FavoriteTest {
    @Test
    void testFavoriteCreation() {
        Favorite favorite = new Favorite("user1", "recipe1");
        assertEquals("user1", favorite.getUserId());
        assertEquals("recipe1", favorite.getRecipeId());
    }

    @Test
    void testSettersAndGetters() {
        Favorite favorite = new Favorite("user1", "recipe1");
        favorite.setUserId("user2");
        favorite.setRecipeId("recipe2");
        assertEquals("user2", favorite.getUserId());
        assertEquals("recipe2", favorite.getRecipeId());
    }
}
