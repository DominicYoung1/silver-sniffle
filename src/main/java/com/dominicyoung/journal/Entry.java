package com.dominicyoung.journal;
import java.awt.Image;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

/*This class will have all the information and memebers for the entries that users will create and add to the journal.*/
@Entity
class Entry {
    @Id
    @GeneratedValue
    Long id;
    String content; //The body of the written entry the users will create.
    @ManyToOne
    User author;    //The user that creates the entry.
    @ManyToOne
    Journal journal;
    LocalDateTime date;    //The date the entry was created and added to the journal.
    ArrayList<String> replyList;    //The will (TEMP) serve as the place holder for replies that the other users can post to an entry.
    ArrayList<Image> doodlesList;   //This will (TEMP AND ALSO HOW THE FUCK WILL THIS WORK) serve as the placeholder for the doodles that users can reply with.
    //The constructor for this class.
    public Entry(){
        
    }
    public Entry(String body, User writer, LocalDateTime createDate, ArrayList<String> replies, ArrayList<Image> drawnReactions){
        content = body;
        author = writer;
        date = createDate;
        replyList = replies;
        doodlesList = drawnReactions;
    }

    //The methods below are the setters and getters for the members on this class.
    //SEE THE METHODS FOR THE ARRAYLISTS FOR CHANGES THEY WILL LIKELY CHANGE.
    
    public Long getId(){
        return id;
    }
    public void setContent(String newContent){
        content = newContent;
    }
    public String getContent(){
        return content;
    }

    public void setAuthor(User newAuthor){
        author = newAuthor;
    }
    public User getAuthor(){
        return author;
    }

    public void setDateAndTime(){
        LocalDateTime newDate = LocalDateTime.now();
        date = newDate;
    }
    public LocalDateTime getDateAndTime(){
        return date;
    }

    public String formatDate(){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        String formattedDate = this.date.format(formatter);
        return formattedDate;
    }

    public void setJournal(Journal newJournal){
        journal = newJournal;
    }

    public Journal getJournal(){
        return journal;
    }

    //There will have to be change here, logic dictates that i need to iterate through the list to find the entry i'd like to change.
    //It is also very possible the i just wont ever need this method, but having it makes me feel like not a loser.
    public void setReplyList(ArrayList<String> newReplyList){
        this.replyList = newReplyList;
    }
    //This will also likely have to change, this seems like something that can be maybe used for the entry search? prob not.
    //Either way there will likely need to have formatting done for this to be useful in any capacity.
    public ArrayList<String> getReplyList(){
        return replyList;
    }

    //There will have to be change here, logic dictates that i need to iterate through the list to find the entry i'd like to change.
    //It is also very possible the i just wont ever need this method, but having it makes me feel like not a loser.
    public void setDoodleList(ArrayList<Image> newDoodleList){
        this.doodlesList = newDoodleList;
    }
    //This will also likely have to change, this seems like something that can be maybe used for the entry search? prob not.
    //Either way there will likely need to have formatting done for this to be useful in any capacity.
    public ArrayList<Image> getDoodleList(){
        return doodlesList;
    }
}

