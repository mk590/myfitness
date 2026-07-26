//package com.mk.myfitness.service;
//
//import io.jsonwebtoken.Claims;
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.SignatureAlgorithm;
//import io.jsonwebtoken.security.Keys;
//import jakarta.annotation.PostConstruct;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Service;
//
//import javax.crypto.SecretKey;
//import java.nio.charset.StandardCharsets;
//import java.util.Date;
//
///**
// * Service responsible for generating and validating JWT tokens.
// */
//@Service
//public class JwtService {
//
//    /**
//     * Secret key loaded from application.yaml.
//     * Must be at least 32 characters for HS256.
//     */
//    @Value("${jwt.secret}")
//    private String secret;
//
//    /**
//     * Token expiration time in milliseconds.
//     */
//    @Value("${jwt.expiration}")
//    private long expiration;
//
//    /**
//     * SecretKey object used for signing and validating JWTs.
//     */
//    private SecretKey secretKey;
//
//    /**
//     * Converts the secret String into a SecretKey once
//     * after Spring creates this bean.
//     */
//    @PostConstruct
//    public void init() {
//        secretKey = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
//    }
//
//    /**
//     * Generates a signed JWT for the given user email.
//     */
//    public String generateToken(String email) {
//
//        return Jwts.builder()
//                .subject(email)                       // Stores the user's identity
//                .issuedAt(new Date())                 // Token creation time
//                .expiration(new Date(System.currentTimeMillis() + expiration))
//                .signWith(secretKey, SignatureAlgorithm.HS256)
//                .compact();
//    }
//
//    /**
//     * Extracts all claims from the token.
//     * Used later during validation.
//     */
//    public Claims extractClaims(String token) {
//
//        return Jwts.parser()
//                .verifyWith(secretKey)
//                .build()
//                .parseSignedClaims(token)
//                .getPayload();
//    }
//
//    /**
//     * Returns the email stored inside the JWT.
//     */
//    public String extractEmail(String token) {
//
//        return extractClaims(token).getSubject();
//    }
//
//    /**
//     * Checks whether the token has expired.
//     */
//    public boolean isTokenExpired(String token) {
//
//        return extractClaims(token)
//                .getExpiration()
//                .before(new Date());
//    }
//
//    /**
//     * Returns true if the token is still valid.
//     */
//    public boolean validateToken(String token) {
//
//        return !isTokenExpired(token);
//    }
//}