//package com.mk.myfitness.entity;
//
//import jakarta.persistence.*;
//
//@Entity
//@Table(name = "app_user")
//public class AppUser {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    @Column(nullable = false, unique = true,length = 100)
//    private String email;
//
//    @Column(nullable = false,length = 100)
//    private String name;
//
//    @Column(nullable = false)
//    private String password;
//
//    // Required No-Arg Constructor
//    protected AppUser() {}
//
//    // Convenience Constructor for testing
//    public AppUser(String name, String email,String password) {
//        this.name = name;
//        this.email = email;
//        this.password=password;
//    }
//
//    // Getters and Setters
//    public Long getId() { return id; }
//    public String getEmail() { return email; }
//    public void setEmail(String email) { this.email = email; }
//    public String getName() { return name; }
//    public void setName(String name) { this.name = name; }
//    public String getPassword() { return password; }
//    public void setPassword(String pass) { this.password = pass; }
//}

package com.mk.myfitness.entity;

import jakarta.persistence.*;
        import lombok.*;

        import java.time.LocalDateTime;

@Entity                     // Marks this class as a database table
@Table(name = "app_user")      // Table name
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AppUser {

    @Id                     // Primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    // Stores the BCrypt hashed password
    @Column(nullable = false)
    private String password;

    @Column(nullable = false,updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}