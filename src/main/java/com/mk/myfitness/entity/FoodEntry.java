package com.mk.myfitness.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "food_entry")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FoodEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Name of the food entered by the user
    @Column(nullable = false)
    private String name;

    private Integer calories;

    private Integer proteins;

    private Integer fats;

    private Integer carbs;

    // Store enum value as text instead of ordinal number
    @Enumerated(EnumType.STRING)
    private FoodType type;

    // Many food entries belong to one user
    @ManyToOne
    @JoinColumn(name = "user_id")
    private AppUser user;
}