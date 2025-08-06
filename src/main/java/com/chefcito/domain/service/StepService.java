package com.chefcito.domain.service;

import com.chefcito.application.port.in.StepUseCases;
import com.chefcito.application.port.out.StepQuery;
import com.chefcito.domain.model.Step;
import java.util.List;

public class StepService implements StepUseCases {
    private final StepQuery stepQuery;

    public StepService(StepQuery stepQuery) {
        this.stepQuery = stepQuery;
    }

    @Override
    public List<Step> getStepsByRecipeId(String recipeId) {
        return stepQuery.getStepsByRecipeId(recipeId);
    }
}
