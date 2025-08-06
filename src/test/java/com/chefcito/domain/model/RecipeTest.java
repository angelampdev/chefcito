package com.chefcito.domain.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RecipeTest {
    @Test
    void testRecipeCreation() {
        Recipe recipe = new Recipe("id1", "Tacos", "Delicious tacos");
        assertEquals("id1", recipe.getId());
        assertEquals("Tacos", recipe.getName());
        assertEquals("Delicious tacos", recipe.getDescription());
    }

    @Test
    void testSettersAndGetters() {
        Recipe recipe = new Recipe("id1", "Tacos", "Delicious tacos");
        recipe.setName("Burritos");
        recipe.setDescription("Tasty burritos");
        assertEquals("Burritos", recipe.getName());
        assertEquals("Tasty burritos", recipe.getDescription());
    }
}
