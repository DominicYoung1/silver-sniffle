package com.dominicyoung.journal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class UserService {
    
    @Autowired
    UserRepository userRepository;
    EntryRepository entryRepository;

    UserService(EntryRepository entryRepository) {
        this.entryRepository = entryRepository;
    }

    public List<User> getAllUsers() {

        List<User> listOfUsers = userRepository.findAll();
        return listOfUsers;
    }

    public User postCreateUser(User user) {
        //TODO: process POST request
        
        return userRepository.save(user);
    }

    public void deleteUser(Long id){
        List<Entry> entries = entryRepository.findAllByAuthor_Id(id);
        User optionalAuthor = userRepository.findByPenName("Deleted User");
        if (optionalAuthor == null){
            User deletedUser = new User("Deleted User", "deleted@deleted.com", "deleted");
            userRepository.save(deletedUser);
            optionalAuthor = deletedUser;
        }
        for (Entry entry : entries){
            entry.author = optionalAuthor;
            entryRepository.save(entry);
        }
        userRepository.deleteById(id);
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
