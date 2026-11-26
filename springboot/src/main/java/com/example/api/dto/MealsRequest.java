package com.example.api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class MealsRequest {

    private String ingredients;

    @JsonProperty("fitness_goal")
    private String fitnessGoal;

    @JsonProperty("allergy_list")
    private String allergyList;

    public String getIngredients() { return ingredients; }
    public void setIngredients(String ingredients) { this.ingredients = ingredients; }

    public String getFitnessGoal() { return fitnessGoal; }
    public void setFitnessGoal(String fitnessGoal) { this.fitnessGoal = fitnessGoal; }

    public String getAllergyList() { return allergyList; }
    public void setAllergyList(String allergyList) { this.allergyList = allergyList; }
}
