package com.chefcito.application.port.in;

import com.chefcito.domain.model.Step;
import java.util.List;

public interface StepUseCases {
    List<Step> getStepsByRecipeId(String recipeId);
}
