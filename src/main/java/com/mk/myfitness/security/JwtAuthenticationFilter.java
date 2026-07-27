package com.mk.myfitness.security;

import com.mk.myfitness.entity.AppUser;
import com.mk.myfitness.repository.AppUserRepo;
import com.mk.myfitness.service.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
//import org.springframework.security.web.filter.OncePerRequestFilter;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

/**
 * Custom JWT Authentication Filter.
 *
 * This filter executes ONCE for every incoming HTTP request.
 *
 * Responsibilities:
 * 1. Read the JWT from the Authorization header.
 * 2. Validate the token.
 * 3. Extract the logged-in user's email.
 * 4. Load the user from the database.
 * 5. Tell Spring Security that this request is authenticated.
 */
@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    // Used to validate tokens and extract user information.
    private final JwtService jwtService;

    // Used to fetch the complete user from the database.
    private final AppUserRepo appUserRepository;

    public JwtAuthenticationFilter(
            JwtService jwtService,
            AppUserRepo appUserRepository) {

        this.jwtService = jwtService;
        this.appUserRepository = appUserRepository;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        /*
         * STEP 1
         * Read the Authorization header.
         *
         * Example:
         *
         * Authorization: Bearer eyJhbGciOiJIUzI1Ni...
         */
        String authHeader = request.getHeader("Authorization");

        /*
         * STEP 2
         * If the header is missing OR doesn't start with "Bearer ",
         * this request does not contain a JWT.
         *
         * Continue to the next filter.
         *
         * This allows endpoints like:
         * /api/auth/register
         * /api/auth/login
         */
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {

            filterChain.doFilter(request, response);
            return;
        }

        /*
         * STEP 3
         * Remove the "Bearer " prefix.
         *
         * Before:
         * Bearer eyJhbGc...
         *
         * After:
         * eyJhbGc...
         */
        String token = authHeader.substring(7);

        /*
         * STEP 4
         * Validate the JWT.
         *
         * Validation checks:
         * - Correct signature
         * - Not expired
         * - Properly formatted
         */
        if (!jwtService.validateToken(token)) {

            filterChain.doFilter(request, response);
            return;
        }

        /*
         * STEP 5
         * Extract the email stored inside the JWT.
         *
         * JWT Payload:
         *
         * {
         *   "sub": "rahul@gmail.com"
         * }
         */
        String email = jwtService.extractEmail(token);

        /*
         * STEP 6
         * If Spring Security has already authenticated this request,
         * don't authenticate again.
         *
         * This avoids duplicate authentication.
         */
        if (SecurityContextHolder.getContext().getAuthentication() == null) {

            /*
             * STEP 7
             * Load the latest user information from the database.
             *
             * We DON'T trust the JWT alone.
             *
             * Example:
             * User may have been deleted
             * User may have been disabled
             */
            AppUser user = appUserRepository
                    .findByEmail(email)
                    .orElse(null);

            if (user != null) {

                /*
                 * STEP 8
                 * Spring Security understands Authentication objects,
                 * not our AppUser directly.
                 *
                 * So convert AppUser into an Authentication object.
                 *
                 * principal   -> Logged-in user
                 * credentials -> null (already authenticated)
                 * authorities -> Empty for now.
                 *
                 * Later we'll add:
                 * ROLE_USER
                 * ROLE_ADMIN
                 */
                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(
                                user,
                                null,
                                Collections.emptyList()
                        );

                /*
                 * STEP 9
                 * Attach request information.
                 *
                 * Stores things like:
                 * - Remote IP
                 * - Session ID (if any)
                 */
                authentication.setDetails(
                        new WebAuthenticationDetailsSource()
                                .buildDetails(request)
                );

                /*
                 * STEP 10 (Most Important)
                 *
                 * Tell Spring Security:
                 *
                 * "This request is authenticated."
                 *
                 * From this point onwards,
                 * every controller and service can access
                 * the logged-in user through SecurityContext.
                 */
                SecurityContextHolder
                        .getContext()
                        .setAuthentication(authentication);
            }
        }

        /*
         * STEP 11
         * Continue the request.
         *
         * If you don't call this,
         * the request stops here and never reaches
         * the controller.
         */
        filterChain.doFilter(request, response);
    }
}