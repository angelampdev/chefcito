package com.chefcito.application.service;

import com.chefcito.domain.model.Step;
import com.chefcito.application.port.in.StepUseCases;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class FakeStepQuery implements com.chefcito.application.port.out.StepQuery {
    @Override
    public List<Step> getStepsByRecipeId(String recipeId) {
        return List.of(new Step("id1", "Chop onions"));
    }
}

public class StepServiceTest {
    @Test
    void testGetStepsByRecipeId() {
        StepUseCases service = new com.chefcito.domain.service.StepService(new FakeStepQuery());
        List<Step> steps = service.getStepsByRecipeId("r1");
        assertEquals(1, steps.size());
        assertEquals("Chop onions", steps.get(0).getInstruction());
    }
}
