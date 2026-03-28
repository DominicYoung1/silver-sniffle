package com.dominicyoung.journal;
import java.awt.Image;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;



/*This class will hold all information and methods that have to do with the user.*/
@Entity
@Table(name = "users")
class User {
    @Id
    @GeneratedValue
    Long id;
    String penName; //This will be the unique id that the user uses to login/or used as there id tag for entries and how they are viewed on the journals.
    String userEmail;     //This could be used for user login/regs when creating the app
    String userPassword;   //This could be the other half of the user login/regs, needs to be encrypted in some way.

    //Empty constructor for constructor overloading for Springboot.
    public User(){

    }
    public User(String tag, String name, String cred ){
        penName = tag;
        userEmail = name;
        userPassword = cred;
    }

    // The following methods are the getter and setter for this class.

    // public void setId(Long newId){
    //     id = newId;
    // }
    public Long getId(){
        return id;
    }
    public void setUserEmail(String newUserEmail){
        userEmail = newUserEmail;
    }
    public String getUserEmail(){
        return userEmail;
    }
    public void setUserPassword(String newPassword){
        userPassword = newPassword;
    }
    public String getUserPassword(){
        return userPassword;
    }

    public void setPenName(String newPenName){
        penName = newPenName;
    }
    public String getPenName(){
        return penName;
    }
    //This method is meant to be the proccess that creates entries by the user.
    //Uses the scanner object reads the user input to fill in the entry object.
    //The entry should then be added to the list of entries.
    public Entry createEntry(){
        //This will need to be rewritten to account for user input coming from clicks and then user input of text.
        Scanner userScanner = new Scanner(System.in);
        System.out.println("Enter your journal entry");
        String userEntry = userScanner.nextLine();
        //System.out.println("Here is your new journal entry: " + userEntry);

        LocalDateTime userEntryDate = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        String date = userEntryDate.format(formatter);

        ArrayList<String> replies = new ArrayList<String>();
        ArrayList<Image> doodles = new ArrayList<Image>();

        Entry newUserEntry = new Entry(userEntry, this, userEntryDate, replies, doodles);
        return newUserEntry;
    }
}
