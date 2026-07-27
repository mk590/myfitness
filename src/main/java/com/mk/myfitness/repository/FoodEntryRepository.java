package com.mk.myfitness.repository;

import com.mk.myfitness.entity.FoodEntry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// Provides CRUD operations for FoodEntry.
public interface FoodEntryRepository extends JpaRepository<FoodEntry, Long> {

    // Returns all food entries that belong to a specific user.
    List<FoodEntry> findByUserId(Long userId);
}