package com.chefcito.infrastructure.persistence.adapter;

import com.chefcito.application.port.out.StepQuery;
import com.chefcito.domain.model.Step;
import com.chefcito.domain.model.Recipe;
import com.chefcito.shared.mapper.RecipeMapper;
import com.chefcito.infrastructure.persistence.repository.RecipeRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class StepQueryAdapter implements StepQuery {
    private final RecipeRepository recipeRepository;

    public StepQueryAdapter(RecipeRepository recipeRepository) {
        this.recipeRepository = recipeRepository;
    }

    @Override
    public List<Step> getStepsByRecipeId(String recipeId) {
        return recipeRepository.findById(Long.parseLong(recipeId))
            .map(RecipeMapper::toDomain)
            .map(Recipe::getSteps)
            .orElse(List.of());
    }
}
// ...existing code...
