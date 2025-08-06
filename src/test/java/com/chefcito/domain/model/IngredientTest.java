package com.chefcito.domain.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class IngredientTest {
    @Test
    void testIngredientCreation() {
        Ingredient ingredient = new Ingredient("id1", "Tomato");
        assertEquals("id1", ingredient.getId());
        assertEquals("Tomato", ingredient.getName());
    }

    @Test
    void testSettersAndGetters() {
        Ingredient ingredient = new Ingredient("id1", "Tomato");
        ingredient.setName("Onion");
        assertEquals("Onion", ingredient.getName());
    }
}
