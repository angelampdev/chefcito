package com.chefcito.domain.model;
import java.util.ArrayList;
import java.util.Collections;

import java.util.List;

public class Step {
    private String id;
    private String instruction;
    private int durationMinutes;
    private List<String> appliancesUsed = new ArrayList<>();

    public Step(String id, String instruction) {
        this.id = id;
        this.instruction = instruction;
        this.durationMinutes = 0;
    }
    public String getId() { return id; }
    public String getInstruction() { return instruction; }
    public void setInstruction(String instruction) { this.instruction = instruction; }
    public int getDurationMinutes() { return durationMinutes; }
    public List<String> getAppliancesUsed() { return Collections.unmodifiableList(appliancesUsed); }
    public void addApplianceUsed(String appliance) { appliancesUsed.add(appliance); }
    // Lógica de negocio: explicación de técnica culinaria
    public String explainTechnique() {
        if (instruction.toLowerCase().contains("sofreír")) {
            return "Sofreír: Cocinar a fuego medio con poca grasa hasta dorar ligeramente.";
        }
        if (instruction.toLowerCase().contains("pochar")) {
            return "Pochar: Cocinar suavemente en líquido a baja temperatura.";
        }
        return "Técnica estándar.";
    }
}