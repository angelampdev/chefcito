package com.chefcito.domain.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StepTest {
    @Test
    void testStepCreation() {
        Step step = new Step("id1", "Chop onions");
        assertEquals("id1", step.getId());
        assertEquals("Chop onions", step.getInstruction());
    }

    @Test
    void testSettersAndGetters() {
        Step step = new Step("id1", "Chop onions");
        step.setInstruction("Fry onions");
        assertEquals("Fry onions", step.getInstruction());
    }
}
