package quickchat;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Login login = new Login();

        System.out.println("=== Registration ===");

        System.out.print("Enter username: ");
        String username = input.nextLine();

        System.out.print("Enter password: ");
        String password = input.nextLine();

        System.out.print("Enter cellphone number (+27xxxxxxxxx): ");
        String phoneNumber = input.nextLine();

        String result = login.registerUser(username, password, phoneNumber);
        System.out.println(result);

        if (result.equals("User registered successfully.")) {

            System.out.println("\n=== Login ===");

            System.out.print("Enter username: ");
            String loginUsername = input.nextLine();

            System.out.print("Enter password: ");
            String loginPassword = input.nextLine();

            boolean loginStatus = login.loginUser(loginUsername, loginPassword);

            System.out.println(login.returnLoginStatus(loginStatus));

            // ================= CHAT SYSTEM =================
            if (loginStatus) {

                Message[] messages = new Message[100];
                int count = 0;
                boolean running = true;

                while (running) {

                    System.out.println("\n=== QuickChat Menu ===");
                    System.out.println("1. Send Message");
                    System.out.println("2. View Messages");
                    System.out.println("3. Message Report");
                    System.out.println("4. Exit");

                    System.out.print("Choose option: ");
                    int choice = input.nextInt();
                    input.nextLine(); // clear buffer

                    switch (choice) {

                        // ================= CASE 1 =================
                        case 1:

                            System.out.print("Enter sender name: ");
                            String sender = input.nextLine();

                            System.out.print("Enter recipient name: ");
                            String recipient = input.nextLine();

                            System.out.print("Enter message (max 250 characters): ");
                            String text = input.nextLine();

                            try {
                                messages[count] = new Message(sender, recipient, text);
                                count++;
                                System.out.println("Message sent successfully!");
                            } 
                            catch (IllegalArgumentException e) {
                                System.out.println(e.getMessage());
                            }

                            break;

                        // ================= CASE 2 =================
                        case 2:

                            System.out.println("\n=== ALL MESSAGES ===");

                            if (count == 0) {
                                System.out.println("No messages available.");
                            } else {
                                for (int i = 0; i < count; i++) {
                                    System.out.println(messages[i].displayMessage());
                                    System.out.println();
                                }
                            }

                            break;

                        // ================= CASE 3 =================
                        case 3:

                            System.out.println("\n=== MESSAGE REPORT ===");
                            System.out.println("Total messages sent: " + count);

                            if (count == 0) {
                                System.out.println("No messages to report.");
                            } else {

                                String[] countedSenders = new String[count];
                                int tracked = 0;

                                for (int i = 0; i < count; i++) {

                                    String senderName = messages[i].getSender();
                                    boolean alreadyCounted = false;

                                    for (int k = 0; k < tracked; k++) {
                                        if (countedSenders[k].equals(senderName)) {
                                            alreadyCounted = true;
                                            break;
                                        }
                                    }

                                    if (!alreadyCounted) {

                                        int senderCount = 0;

                                        for (int j = 0; j < count; j++) {
                                            if (messages[j].getSender().equals(senderName)) {
                                                senderCount++;
                                            }
                                        }

                                        System.out.println(senderName + " sent " + senderCount + " message(s).");

                                        countedSenders[tracked] = senderName;
                                        tracked++;
                                    }
                                }
                            }

                            break;

                        // ================= CASE 4 =================
                        case 4:

                            System.out.println("\nThank you for using QuickChat. Goodbye!");
                            running = false;
                            break;

                        default:

                            System.out.println("Invalid option. Try again.");
                    }
                }
            }
        }

        input.close();
    }
}