package com.chefcito.infrastructure.persistence.adapter;

import com.chefcito.application.port.out.RecipeQuery;
import com.chefcito.domain.model.Recipe;
import com.chefcito.shared.mapper.RecipeMapper;
import com.chefcito.infrastructure.persistence.repository.RecipeRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.stream.Collectors;

@Repository
public class RecipeQueryAdapter implements RecipeQuery {
    private final RecipeRepository recipeRepository;

    public RecipeQueryAdapter(RecipeRepository recipeRepository) {
        this.recipeRepository = recipeRepository;
    }

    @Override
    public List<Recipe> findByIngredients(List<String> ingredients) {
        return recipeRepository.findAll().stream()
            .filter(entity -> ingredients.stream().allMatch(i -> entity.getIngredients().contains(i)))
            .map(RecipeMapper::toDomain)
            .collect(Collectors.toList());
    }

    @Override
    public Recipe getRecipeById(String id) {
        return recipeRepository.findById(Long.parseLong(id))
            .map(RecipeMapper::toDomain)
            .orElse(null);
    }

    @Override
    public List<Recipe> getAllRecipes() {
        return recipeRepository.findAll().stream()
            .map(RecipeMapper::toDomain)
            .collect(Collectors.toList());
    }
}
// ...existing code...
