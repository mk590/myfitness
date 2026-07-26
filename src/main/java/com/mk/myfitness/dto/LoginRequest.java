package com.mk.myfitness.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter                 // Generates getter methods for all fields.
@Setter                 // Generates setter methods for all fields.
@NoArgsConstructor      // Generates a no-argument constructor.
@AllArgsConstructor     // Generates a constructor with all fields.
public class LoginRequest {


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

// conversion of the json to the java object is done automatically , ig the name of the fields i have to keep it same for conversion