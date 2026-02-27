import java.awt.Image;
import java.util.ArrayList;

/*This class will have all the information and memebers for the entries that users will create and add to the journal. */
class Entry {
    String content; //The body of the written entry the users will create.
    User author;    //The user that creates the entry.
    String date;    //The date the entry was created and added to the journal.
    ArrayList<String> replyList;    //The will (TEMP) serve as the place holder for replies that the other users can post to an entry.
    ArrayList<Image> doodlesList;   //This will (TEMP AND ALSO HOW THE FUCK WILL THIS WORK) serve as the placeholder for the doodles that users can reply with.

    //The constructor for this class.
    public Entry(String body, User writer, String createDate, ArrayList<String> replies, ArrayList<Image> drawnReactions){
        content = body;
        author = writer;
        date = createDate;
        replyList = replies;
        doodlesList = drawnReactions;
    }
}

