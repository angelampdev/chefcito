package com.chefcito.application.port.out;

import java.util.List;
import com.chefcito.domain.model.Step;

public interface StepQuery {
    List<Step> getStepsByRecipeId(String recipeId);
}
