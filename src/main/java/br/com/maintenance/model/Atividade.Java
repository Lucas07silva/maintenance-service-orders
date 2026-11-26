package br.com.maintenance.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;

public class Atividade {
    @NotBlank(message = "A descrição da atividade é obrigatória.")
    private String description;
    private Boolean completed;
    @PositiveOrZero(message = "As horas da atividade não podem ser negativas.")
    private Double hours;

    public Atividade() {}
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Boolean getCompleted() { return completed; }
    public void setCompleted(Boolean completed) { this.completed = completed; }
    public Double getHours() { return hours; }
    public void setHours(Double hours) { this.hours = hours; }
}
