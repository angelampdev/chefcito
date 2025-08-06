package com.chefcito.shared.mapper;

import com.chefcito.domain.model.Recipe;
import com.chefcito.infrastructure.persistence.entity.RecipeEntity;
import java.util.stream.Collectors;

public class RecipeMapper {
    public static Recipe toDomain(RecipeEntity entity) {
        Recipe recipe = new Recipe(
            String.valueOf(entity.getId()),
            entity.getName(),
            entity.getDescription()
        );
        entity.getIngredients().forEach(i -> recipe.addIngredient(/* map ingredient if needed */ null));
        entity.getSteps().forEach(s -> recipe.addStep(/* map step if needed */ null));
        entity.getAppliancesRequired().forEach(recipe::addApplianceRequired);
        entity.getTags().forEach(recipe::addTag);
        return recipe;
    }

    public static RecipeEntity toEntity(Recipe domain) {
        RecipeEntity entity = new RecipeEntity();
        entity.setName(domain.getName());
        entity.setDescription(domain.getDescription());
        entity.setIngredients(domain.getIngredients().stream().map(i -> i.getName()).collect(Collectors.toList()));
        entity.setSteps(domain.getSteps().stream().map(s -> s.getInstruction()).collect(Collectors.toList()));
        entity.setAppliancesRequired(domain.getAppliancesRequired());
        entity.setTags(domain.getTags());
        return entity;
    }
}
