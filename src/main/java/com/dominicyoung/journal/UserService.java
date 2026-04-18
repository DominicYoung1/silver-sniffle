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

    public User updateUser(Long id, User updatedUser){
        Optional<User> existingUser = userRepository.findById(id);
        if (existingUser.isPresent()){
            User oGUser = existingUser.get();
            if (updatedUser.penName != null){

                oGUser.penName = updatedUser.penName;
            }
            if (updatedUser.userPassword != null){

                oGUser.userPassword = updatedUser.userPassword;
            }
            userRepository.save(oGUser);
            return oGUser;
        }
        throw new RuntimeException("User not found.");
    }
}
