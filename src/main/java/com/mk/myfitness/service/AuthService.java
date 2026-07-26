package com.mk.myfitness.service;

import com.mk.myfitness.dto.AuthResponse;
import com.mk.myfitness.dto.LoginRequest;
import com.mk.myfitness.dto.AuthResponse;
import com.mk.myfitness.entity.AppUser;
import com.mk.myfitness.repository.AppUserRepo;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    AppUserRepo appUserRepo;
    BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    JwtService jwtService;
    public AuthService(AppUserRepo ip_repo,JwtService ip_jwt){
        this.appUserRepo=ip_repo;
        this.jwtService=ip_jwt;
    }

    public AuthResponse authenticateUser(LoginRequest req){
//        AppUser fetched_user=appUserRepo.findByEmail(req.getEmail()); //-- due to use optional i have to modify here
        AppUser fetched_user=appUserRepo.findByEmail(req.getEmail()).orElseThrow(()->new RuntimeException("user not found"));
        if (!passwordEncoder.matches(
                req.getPassword(),
                fetched_user.getPassword())) {

            throw new RuntimeException("Invalid password");
        }


        String token = jwtService.generateToken(fetched_user.getEmail());
        return new AuthResponse(token);
    }
}
