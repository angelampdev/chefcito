package com.chefcito.domain.service;

import com.chefcito.application.port.in.RecipeUseCases;
import com.chefcito.application.port.out.RecipeQuery;
import com.chefcito.domain.model.Recipe;
import java.util.List;

public class RecipeService implements RecipeUseCases {
    private final RecipeQuery recipeQuery;

    public RecipeService(RecipeQuery recipeQuery) {
        this.recipeQuery = recipeQuery;
    }

    @Override
    public List<Recipe> findRecipesByIngredients(List<String> ingredients) {
        return recipeQuery.findByIngredients(ingredients);
    }

    @Override
    public Recipe getRecipeById(String id) {
        return recipeQuery.getRecipeById(id);
    }

    @Override
    public List<Recipe> getAllRecipes() {
        return recipeQuery.getAllRecipes();
    }
}
