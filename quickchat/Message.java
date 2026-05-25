package quickchat;

public class Message {

    private String messageId;
    private String sender;
    private String recipient;
    private String messageText;

    public Message(String sender, String recipient, String messageText) {

        if (messageText.length() > 250) {
            throw new IllegalArgumentException("Message exceeds 250 character limit.");
        }

        this.sender = sender;
        this.recipient = recipient;
        this.messageText = messageText;

        this.messageId = generateMessageId();
    }

    // Generate ID
    private String generateMessageId() {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        StringBuilder id = new StringBuilder();

        for (int i = 0; i < 5; i++) {
            int index = (int) (Math.random() * chars.length());
            id.append(chars.charAt(index));
        }

        return id.toString();
    }

    // Getters
    public String getSender() {
        return sender;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessageId() {
        return messageId;
    }

    public String getMessageText() {
        return messageText;
    }

    // Display (clean rubric output)
    public String displayMessage() {
        return "Message ID: " + messageId +
                "\nFrom: " + sender +
                "\nTo: " + recipient +
                "\nMessage: " + messageText;
    }
}
