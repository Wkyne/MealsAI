package com.example.api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class Meal {

    @JsonProperty("dish_name")
    private String dishName;

    @JsonProperty("brief_description")
    private String briefDescription;

    @JsonProperty("estimated_macros")
    private String estimatedMacros;

    @JsonProperty("full_recipe")
    private List<String> fullRecipe;

    public String getDishName() { return dishName; }
    public void setDishName(String dishName) { this.dishName = dishName; }

    public String getBriefDescription() { return briefDescription; }
    public void setBriefDescription(String briefDescription) { this.briefDescription = briefDescription; }

    public String getEstimatedMacros() { return estimatedMacros; }
    public void setEstimatedMacros(String estimatedMacros) { this.estimatedMacros = estimatedMacros; }

    public List<String> getFullRecipe() { return fullRecipe; }
    public void setFullRecipe(List<String> fullRecipe) { this.fullRecipe = fullRecipe; }
}
