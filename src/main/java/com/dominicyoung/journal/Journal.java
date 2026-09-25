package com.dominicyoung.journal;
import java.util.List;
import java.util.ArrayList;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;

/*This class will serve as the journal or 'container' for the entries. It will have a list of assigned writers and the list of entries. */
@Entity
class Journal{
    @Id
    @GeneratedValue
    Long id;
    @OneToMany
    List<Entry> record;    //This will serve as the body of the journal that will hold all of the entries.
    @ManyToMany
    List<User> writers;    //This will be the list of users that are able to write/read on the journal.
    String journalName;    //This will be the name of the journal for the users to see.

    //The constructor the for this class.
    public Journal(){
        
    }
    //public Journal(ArrayList<Entry> log, ArrayList<User> assignedUsers){
    //     record = log;
    //     writers = assignedUsers;
    // }

    //The following are the setters and getters for the class.
    //The logic for setters and getters for ArrayList members seems kind of jank, there will need to be changes to what is here for sure.
    //There will likely need to be formatting done, and/or iteration through the lists.

    public Long getId(){
        return id;
    }
    
    public void setRecord(ArrayList<Entry> newRecord){
        this.record = newRecord;
    }
    public List<Entry> getRecord(){
        return record;
    }

    public void setWriters(ArrayList<User> newWriters){
        this.writers = newWriters;
    }
    public List<User> getWriters(){
        return writers;
    }

    public String getJournalName(){
        return journalName;
    }
    public void setJournalName(String newJournalName){
        this.journalName = newJournalName;
    }

    //This method is for adding a new entry to the journal.
    public void addEntry(Entry newEntry){
        record.add(newEntry);
    }
}