package com.chefcito.domain.model;
import java.util.ArrayList;
import java.util.Collections;

import java.util.List;

public class Recipe {
    private String id;
    private String name;
    private String description;
    private List<Ingredient> ingredients = new ArrayList<>();
    private List<Step> steps = new ArrayList<>();
    private List<String> appliancesRequired = new ArrayList<>();
    private List<String> tags = new ArrayList<>(); // ej: "vegetariana", "rápida", "sin gluten"

    public Recipe(String id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }
    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public List<Ingredient> getIngredients() { return Collections.unmodifiableList(ingredients); }
    public List<Step> getSteps() { return Collections.unmodifiableList(steps); }
    public List<String> getAppliancesRequired() { return Collections.unmodifiableList(appliancesRequired); }
    public List<String> getTags() { return Collections.unmodifiableList(tags); }
    public void addIngredient(Ingredient ingredient) { ingredients.add(ingredient); }
    public void addStep(Step step) { steps.add(step); }
    public void addApplianceRequired(String appliance) { appliancesRequired.add(appliance); }
    public void addTag(String tag) { tags.add(tag); }
    // Lógica de negocio: verificar si la receta es posible con los ingredientes disponibles
    public boolean isPossibleWithIngredients(List<String> availableIngredients) {
        for (Ingredient ingredient : ingredients) {
            if (!availableIngredients.contains(ingredient.getName()) && !ingredient.isOptional()) {
                return false;
            }
        }
        return true;
    }
    // Lógica de negocio: adaptar receta según electrodomésticos disponibles
    public void adaptToAppliances(List<String> availableAppliances) {
        appliancesRequired.removeIf(appliance -> !availableAppliances.contains(appliance));
    }
}