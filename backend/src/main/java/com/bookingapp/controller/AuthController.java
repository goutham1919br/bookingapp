
package com.bookingapp.controller;

import com.bookingapp.entity.User;
import com.bookingapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

/*
 Simple auth controller for dev:
 - POST /api/auth/register  {name, email, password, role}
 - POST /api/auth/login     {email, password} -> returns user (no JWT in dev)
*/
@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private UserRepository userRepository;

    @PostMapping("/register")
    public User register(@RequestBody User request){
        // naive: check existing
        Optional<User> ex = userRepository.findByEmail(request.getEmail());
        if(ex.isPresent()){
            throw new RuntimeException("Email already used");
        }
        userRepository.save(request);
        request.setPassword(null);
        return request;
    }

    @PostMapping("/login")
    public User login(@RequestBody User request){
        Optional<User> u = userRepository.findByEmail(request.getEmail());
        if(u.isEmpty() || !u.get().getPassword().equals(request.getPassword())){
            throw new RuntimeException("Invalid credentials");
        }
        User user = u.get();
        user.setPassword(null);
        return user;
    }
}
