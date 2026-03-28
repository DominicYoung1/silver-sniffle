package com.dominicyoung.journal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class UserService {
    
    @Autowired
    UserRepository userRepository;

    public List<User> getAllUsers() {

        List<User> listOfUsers = userRepository.findAll();
        return listOfUsers;
    }

    public User postCreateUser(User user) {
        //TODO: process POST request
        
        return userRepository.save(user);
    }
}
