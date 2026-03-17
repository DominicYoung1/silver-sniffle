package main.java.com.dominicyoung.journal;
import java.awt.Image;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;



/*This class will hold all information and methods that have to do with the user.*/

class User {
    String iD; //This will be the unique id that the user uses to login/or used as there id tag for entries and how they are viewed on the journals.
    //String userEmail;     //This could be used for user login/regs when creating the app
    //String userPassword   //This could be the other half of the user login/regs, needs to be encrypted in some way.

    public User(String tag ){
        iD = tag;
    }

    //The two following methods are the getter and setter for this class.
    public void setID(String newID){
        iD = newID;
    }
    public String getID(){
        return iD;
    }
    //This method is meant to be the proccess that creates entries by the user.
    //Uses the scanner object reads the user input to fill in the entry object.
    //The entry should then be added to the list of entries.
    public Entry createEntry(){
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
