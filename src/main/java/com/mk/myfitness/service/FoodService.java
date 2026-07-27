package com.mk.myfitness.service;

import com.mk.myfitness.dto.FoodEntryRequest;
import com.mk.myfitness.entity.AppUser;
import com.mk.myfitness.entity.FoodEntry;
import com.mk.myfitness.repository.FoodEntryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * Handles business logic related to food entries.
 */
@Service
@RequiredArgsConstructor
public class FoodService {

    // Repository used to store food entries.
    private final FoodEntryRepository foodEntryRepository;

    /**
     * Creates a new food entry for the authenticated user.
     *
     * @param request Food details received from client.
     * @param user Authenticated user obtained from JWT.
     */
    public void addFood(FoodEntryRequest request, AppUser user) {

        /*
         * Create a new entity object that will be stored
         * inside the database.
         */
        FoodEntry food = new FoodEntry();

        /*
         * Copy values from DTO to Entity.
         */
        food.setName(request.getName());
        food.setCalories(request.getCalories());
        food.setProteins(request.getProteins());
        food.setFats(request.getFats());
        food.setCarbs(request.getCarbs());
        food.setType(request.getType());

        /*
         * Associate this food entry with
         * the currently authenticated user.
         */
        food.setUser(user);

        /*
         * Persist into PostgreSQL.
         */
        foodEntryRepository.save(food);
    }
}