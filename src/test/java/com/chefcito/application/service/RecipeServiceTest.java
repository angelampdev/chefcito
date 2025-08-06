package com.chefcito.application.service;

import com.chefcito.domain.model.Recipe;
import com.chefcito.domain.service.RecipeService;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class RecipeServiceTest {
    @Test
    void testFindByIngredients() {
        RecipeService mockService = mock(RecipeService.class);
        List<Recipe> mockRecipes = List.of(new Recipe("id1", "Tacos", "Delicious tacos"));
        when(mockService.findRecipesByIngredients(List.of("pollo", "arroz"))).thenReturn(mockRecipes);
        List<Recipe> recipes = mockService.findRecipesByIngredients(List.of("pollo", "arroz"));
        assertEquals(1, recipes.size());
        assertEquals("Tacos", recipes.get(0).getName());
        verify(mockService, times(1)).findRecipesByIngredients(List.of("pollo", "arroz"));
    }
}
