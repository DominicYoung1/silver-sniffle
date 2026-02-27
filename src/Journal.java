
import java.util.ArrayList;

/*This class will serve as the journal or 'container' for the entries. It will have a list of assigned writers and the list of entries. */
class Journal{
    ArrayList<Entry> record;    //This will serve as the body of the journal that will hold all of the entries.
    ArrayList<User> writers;    //This will be the list of users that are able to write/read on the journal.

    //The constructor the for this class.
    public Journal(ArrayList<Entry> log, ArrayList<User> assignedUsers){
        log = record;
        assignedUsers = writers;
    }
}