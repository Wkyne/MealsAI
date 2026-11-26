package com.example.api;

import com.example.api.dto.MealsRequest;
import com.example.api.dto.MealsResponse;
import com.example.api.service.MealsService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*", allowedHeaders = "*",
        methods = {RequestMethod.POST, RequestMethod.OPTIONS})
public class MealsController {

    private static final Logger logger = LoggerFactory.getLogger(MealsController.class);

    private final MealsService mealsService;

    public MealsController(MealsService mealsService) {
        this.mealsService = mealsService;
    }

    @PostMapping("/meals")
    public ResponseEntity<?> getMeals(@RequestBody MealsRequest request) {

        if (request.getIngredients() == null || request.getIngredients().isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("error", "ingredients is required"));
        }
        if (request.getFitnessGoal() == null || request.getFitnessGoal().isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("error", "fitness_goal is required"));
        }

        try {
            MealsResponse mealsResponse = mealsService.generateMeals(request);
            return ResponseEntity.ok(mealsResponse);
        } catch (Exception e) {
            logger.error("Error generating meals", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Failed to generate meals: " + e.getMessage()));
        }
    }
}
