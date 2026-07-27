package com.mk.myfitness.controller;

import com.mk.myfitness.dto.AuthResponse;
import com.mk.myfitness.dto.LoginRequest;
import com.mk.myfitness.dto.RegisterRequest;
import com.mk.myfitness.entity.AppUser;
import com.mk.myfitness.service.AuthService;
import com.mk.myfitness.service.UserService;
import org.apache.catalina.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

private final UserService userService;
private final AuthService authService;
public AuthController(UserService ip_us,AuthService ip_as){
    this.userService=ip_us;
    this.authService=ip_as;
}

    @PostMapping("/register")
    public ResponseEntity<AppUser> registerUser(@RequestBody RegisterRequest request) {
        AppUser savedUser=userService.registerUser(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedUser);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> validateUser(@RequestBody LoginRequest request){
    AuthResponse fetched_user= authService.authenticateUser(request);
    return ResponseEntity.status(HttpStatus.ACCEPTED).body(fetched_user);
    }
}
