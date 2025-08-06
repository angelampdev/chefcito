package com.chefcito.infrastructure.web;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.chefcito.application.port.in.RecipeUseCases;
import com.chefcito.domain.model.Recipe;
import java.util.List;

@RestController
@RequestMapping("/recipes")
public class RecipeController {
    private final RecipeUseCases recipeUseCases;

    @Autowired
    public RecipeController(RecipeUseCases recipeUseCases) {
        this.recipeUseCases = recipeUseCases;
    }

    @PostMapping("/by-ingredients")
    public List<Recipe> getRecipesByIngredients(@RequestBody IngredientsRequest request) {
        return recipeUseCases.findRecipesByIngredients(request.getIngredients());
    }

    @GetMapping("/{id}/steps")
    public List<?> getRecipeSteps(@PathVariable String id) {
        Recipe recipe = recipeUseCases.getRecipeById(id);
        return recipe != null ? recipe.getSteps() : List.of();
    }

    @GetMapping
    public List<Recipe> getAllRecipes() {
        return recipeUseCases.getAllRecipes();
    }

    public static class IngredientsRequest {
        private List<String> ingredients;
        public List<String> getIngredients() { return ingredients; }
        public void setIngredients(List<String> ingredients) { this.ingredients = ingredients; }
    }
}
