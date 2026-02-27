import java.awt.Image;
import java.util.ArrayList;

/*This class will have all the information and memebers for the entries that users will create and add to the journal. */
class Entry {
    String content;
    User author;
    String date;
    ArrayList<String> replyList;
    ArrayList<Image> doodlesList;
}