package com.mk.myfitness.service;

import com.mk.myfitness.entity.AppUser;
import com.mk.myfitness.repository.AppUserRepo;
import com.mk.myfitness.dto.RegisterRequest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

        //dependancy injection through constructor most recommanded one , if i wnat it to be immutable , i can use final here
        AppUserRepo appUserRepo;
    BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        public UserService(AppUserRepo inp_appUserRepo){
            this.appUserRepo=inp_appUserRepo;
        }

        public AppUser registerUser(RegisterRequest request){
            if(appUserRepo.existsByEmail(request.getEmail())){
                throw  new RuntimeException("user already exist with the mail use another email id");
            }
            String hashedPassword =
                    passwordEncoder.encode(request.getPassword());
            AppUser user=AppUser.builder().email(request.getEmail()).name(request.getName()).password(hashedPassword).build();

            return appUserRepo.save(user);
        }

}
