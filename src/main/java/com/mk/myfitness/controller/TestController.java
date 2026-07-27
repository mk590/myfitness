package com.mk.myfitness.controller;

import com.mk.myfitness.entity.AppUser;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Test controller used to verify that JWT authentication
 * is working correctly.
 *
 * This endpoint should only work when a valid JWT is sent.
 */
@RestController
public class TestController {

    /**
     * GET /test
     *
     * Spring automatically injects the Authentication object
     * from the SecurityContext.
     *
     * If JwtAuthenticationFilter has successfully authenticated
     * the request, the principal will be our AppUser object.
     */
    @GetMapping("/test")
    public String test(Authentication authentication) {

        // Retrieve the authenticated user stored by JwtAuthenticationFilter.
        AppUser user = (AppUser) authentication.getPrincipal();

        // Return only the user's email.
        return user.getEmail();
    }
}