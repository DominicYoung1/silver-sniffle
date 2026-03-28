package com.dominicyoung.journal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.*;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
public class UserController {
    
    @Autowired
    UserRepository userRepository;

    @GetMapping("/users")
    public List<User> getAllUsers() {

        List<User> listOfUsers = userRepository.findAll();
        return listOfUsers;
    }

    @PostMapping("/users")
    public User postCreateUser(@RequestBody User user) {
        //TODO: process POST request
        
        return userRepository.save(user);
    }
    
    
}
