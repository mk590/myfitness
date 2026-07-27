package com.mk.myfitness.dto;

import com.mk.myfitness.entity.FoodType;
import lombok.Getter;
import lombok.Setter;

/**
 * DTO representing the food information sent by the client.
 *
 * User is NOT included because the authenticated user
 * is obtained from the JWT.
 */
@Getter
@Setter
public class FoodEntryRequest {

    // Name of food
    private String name;

    // Nutrition values
    private int calories;
    private int proteins;
    private int fats;
    private int carbs;

    // BREAKFAST / LUNCH / DINNER / SNACKS
    private FoodType type;
}