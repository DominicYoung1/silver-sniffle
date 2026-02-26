import java.util.Scanner;

class User {
    String iD; 
    //String userEmail;
    //String userPassword

    public User(String tag ){
        iD = tag;
    }

    private void createEntry(){
        Scanner userScanner = new Scanner(System.in);
        System.out.println("Enter your journal entry");

        String userEntry = userScanner.nextLine();
        System.out.println("Here is your new journal entry: " + userEntry);
    }
}
