/**
 *
 * @author moele
 */
import java.util.ArrayList;
import java.util.Scanner;

class messagemethods {

    private String  messageID;
    private int     messageNumber;
    private String  recipient;
    private String  messageText;
    private String  messageHash;
    private Scanner scanner;
    //This line creates the array that will hold all the methods
    private static ArrayList<String> allSentMessages = new ArrayList<>();
    private static int totalMessagesSent = 0;

    //This constructor runs when a new message object is create
    messagemethods(int msgCount, Scanner scanner) {
        this.messageNumber = msgCount;
        this.messageID     = generateID();
        this.scanner       = scanner;
    }

    // Generates 10 random ID digits 
    private String generateID() {
        long id = (long)(Math.random() * 9_000_000_000L) + 1_000_000_000L;
        return String.valueOf(id);
    }

    public boolean checkMessageID(String messageID) {
        return messageID.length() <= 10;
    }

    public String checkRecipientCell(String cell) {
        if (cell.startsWith("+") && cell.length() <= 12) {
            return "Cell number accepted.";
        }
        return "Invalid cell number. Must start with + and be no more than 12 characters.";
    }

    
    public String createMessageHash() {
        String idStart = messageID.length() >= 2
            ? messageID.substring(0, 2)
            : messageID;

        String[] words    = messageText.trim().split("\\s+");
        String firstWord  = words.length > 0 ? words[0] : "";
        String lastWord   = words.length > 1 ? words[words.length - 1] : firstWord;

        this.messageHash  = (idStart + ":" + messageNumber + ":" + firstWord + lastWord).toUpperCase();
        return this.messageHash;
    }

    public String messageSent() {
        System.out.println("\nWhat would you like to do?");
        System.out.println("1) Send Message");
        System.out.println("2) Discard Message");
        System.out.println("3) Store Message to send later");
        System.out.print("Your choice: ");

        String choice = scanner.nextLine();

        switch (choice) {
            case "1":
                totalMessagesSent++;
                allSentMessages.add(
                    "ID: " + messageID + "  |  Hash: " + messageHash +
                    "  |  To: " + recipient + "  |  Msg: " + messageText
                );
                return "Message successfully sent.";

            case "2":
                return "Message discarded.";

            case "3":
                storeMessage();
                return "unavailable coming soon.";

            default:
                return "Invalid choice. Please select 1, 2, or 3.";
        }
    }

    public void storeMessage() {
        String json =
            "{\n" +
            "  \"messageID\": \""    + messageID    + "\",\n" +
            "  \"messageNumber\": "  + messageNumber + ",\n"  +
            "  \"recipient\": \""    + recipient    + "\",\n" +
            "  \"message\": \""      + messageText  + "\",\n" +
            "  \"hash\": \""         + messageHash  + "\"\n"  +
            "}\n";

        try (java.io.FileWriter fw = new java.io.FileWriter("stored_messages.json", true)) {
            fw.write(json);
            System.out.println("Saved to stored_messages.json");
        } catch (java.io.IOException e) {
            System.out.println("Could not save: " + e.getMessage());
        }
    }

    
    public static String printMessages() {
        if (allSentMessages.isEmpty()) {
            return "No messages were sent this session.";
        }
        StringBuilder sb = new StringBuilder("\n===== ALL SENT MESSAGES =====\n");
        for (String msg : allSentMessages) {
            sb.append("→ ").append(msg).append("\n");
        }
        return sb.toString();
    }

    public static int returnTotalMessages() {
        return totalMessagesSent;
    }

    // Setters
    public void setRecipient  (String r) { recipient   = r; }
    public void setMessageText(String m) { messageText = m; }

    // Getters
    public String getMessageID  () { return messageID;   }
    public String getMessageHash() { return messageHash; }
    public String getRecipient  () { return recipient;   }
    public String getMessageText() { return messageText; }
}
