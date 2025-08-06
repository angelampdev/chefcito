package com.chefcito.application.port.out;

import java.util.List;
import com.chefcito.domain.model.Recipe;

public interface RecipeQuery {
    List<Recipe> findByIngredients(List<String> ingredients);
    Recipe getRecipeById(String id);
    List<Recipe> getAllRecipes();
}
