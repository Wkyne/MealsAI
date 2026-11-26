package com.example.api.service;

import com.example.api.dto.MealsRequest;
import com.example.api.dto.MealsResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class MealsService {

    private static final Logger logger = LoggerFactory.getLogger(MealsService.class);

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper mapper = new ObjectMapper();

    private final String djangoUrl = "http://django:8000/api/meals";

    public MealsResponse generateMeals(MealsRequest request) throws Exception {

        logger.info("Forwarding request to Django - goal: {}, ingredients: {}, allergies: {}",
                request.getFitnessGoal(), request.getIngredients(), request.getAllergyList());

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        String jsonBody = mapper.writeValueAsString(request);
        HttpEntity<String> httpEntity = new HttpEntity<>(jsonBody, headers);

        ResponseEntity<String> response = restTemplate.postForEntity(djangoUrl, httpEntity, String.class);

        logger.info("Django responded with status: {}", response.getStatusCode());
        logger.info("Django body: {}", response.getBody());

        return mapper.readValue(response.getBody(), MealsResponse.class);
    }
}
