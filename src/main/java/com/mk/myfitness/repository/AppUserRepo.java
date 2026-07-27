package com.mk.myfitness.repository;

import com.mk.myfitness.entity.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

// Spring automatically creates the implementation at runtime.
public interface AppUserRepo extends JpaRepository<AppUser, Long> {

    // Finds a user by email.
    // Spring derives the SQL query from the method name.
    Optional<AppUser> findByEmail(String email);

    // Checks if a user with the given email already exists.
    boolean existsByEmail(String email);
}