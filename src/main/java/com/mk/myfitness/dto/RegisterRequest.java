package com.mk.myfitness.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO (Data Transfer Object) for user registration.
 *
 * This class represents the JSON payload received from the client
 * when a new user signs up.
 *
 * Example JSON:
 * {
 *   "name": "Rahul Sharma",
 *   "email": "rahul@example.com",
 *   "password": "myPassword123"
 * }
 */
@Getter                 // Generates getter methods for all fields.
@Setter                 // Generates setter methods for all fields.
@NoArgsConstructor      // Generates a no-argument constructor.
@AllArgsConstructor     // Generates a constructor with all fields.
public class RegisterRequest {

    /**
     * Full name entered by the user.
     */
    private String name;

    /**
     * User's email address.
     * This will later be checked for uniqueness.
     */
    private String email;

    /**
     * Plain-text password received from the client.
     *
     * IMPORTANT:
     * This is NEVER stored directly in the database.
     * The service layer will hash it using BCrypt
     * before saving the user.
     */
    private String password;
}