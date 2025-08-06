package com.chefcito.domain.model;

public class Ingredient {
    private String id;
    private String name;
    private String quantity; // ej: "2 cucharadas", "500g"
    private boolean optional;

    public Ingredient(String id, String name) {
        this.id = id;
        this.name = name;
        this.quantity = "";
        this.optional = false;
    }
    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getQuantity() { return quantity; }
    public boolean isOptional() { return optional; }
}