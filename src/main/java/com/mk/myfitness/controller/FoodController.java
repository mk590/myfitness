package com.mk.myfitness.controller;

import com.mk.myfitness.dto.FoodEntryRequest;
import com.mk.myfitness.entity.AppUser;
import com.mk.myfitness.service.FoodService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

/**
 * Handles food related APIs.
 *
 * These endpoints are protected.
 * A valid JWT must be supplied.
 */
@RestController
@RequestMapping("/api/food")
@RequiredArgsConstructor
public class FoodController {

    private final FoodService foodService;

    /**
     * Creates a new food entry.
     *
     * Spring automatically injects the Authentication object.
     * Since JwtAuthenticationFilter already authenticated
     * the request, the principal is our AppUser.
     */
    @PostMapping
    public String addFood(
            @RequestBody FoodEntryRequest request,
            Authentication authentication) {

        /*
         * Get the currently logged-in user.
         */
        AppUser user = (AppUser) authentication.getPrincipal();

        /*
         * Save food entry.
         */
        foodService.addFood(request, user);

        return "Food entry added successfully.";
    }
}