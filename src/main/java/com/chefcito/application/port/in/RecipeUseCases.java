package com.chefcito.application.port.in;

import com.chefcito.domain.model.Recipe;
import java.util.List;

public interface RecipeUseCases {
    List<Recipe> findRecipesByIngredients(List<String> ingredients);
    Recipe getRecipeById(String id);
    List<Recipe> getAllRecipes();
}
