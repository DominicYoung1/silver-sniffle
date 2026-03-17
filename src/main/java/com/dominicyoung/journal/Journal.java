package main.java.com.dominicyoung.journal;
import java.util.ArrayList;

/*This class will serve as the journal or 'container' for the entries. It will have a list of assigned writers and the list of entries. */
class Journal{
    ArrayList<Entry> record;    //This will serve as the body of the journal that will hold all of the entries.
    ArrayList<User> writers;    //This will be the list of users that are able to write/read on the journal.

    //The constructor the for this class.
    public Journal(ArrayList<Entry> log, ArrayList<User> assignedUsers){
        record = log;
        writers = assignedUsers;
    }

    //The following are the setters and getters for the class.
    //The logic for setters and getters for ArrayList members seems kind of jank, there will need to be changes to what is here for sure.
    //There will likely need to be formatting done, and/or iteration through the lists.
    public void setRecord(ArrayList<Entry> newRecord){
        this.record = newRecord;
    }
    public ArrayList<Entry> getRecord(){
        return record;
    }

    public void setWriters(ArrayList<User> newWriters){
        this.writers = newWriters;
    }
    public ArrayList<User> getWriters(){
        return writers;
    }

    //This method is for adding a new entry to the journal.
    public void addEntry(Entry newEntry){
        record.add(newEntry);
    }
}