package quickchat;

public class Login {

    private String storedUsername;
    private String storedPassword;

    // Registration
    public String registerUser(String username, String password, String phoneNumber) {

        // Username: must contain "_" and be <= 5 chars
        if (!username.contains("_") || username.length() > 5) {
            return "Username is not correctly formatted (must contain '_' and be max 5 characters).";
        }

        // Password rules
        if (!checkPasswordComplexity(password)) {
            return "Password is not correctly formatted (min 8 chars, 1 uppercase, 1 number, 1 special character).";
        }

        // Phone validation (+27 format)
        if (!phoneNumber.startsWith("+27") || phoneNumber.length() != 12) {
            return "Cellphone number incorrectly formatted or missing international code.";
        }

        storedUsername = username;
        storedPassword = password;

        return "User registered successfully.";
    }

    // Login
    public boolean loginUser(String username, String password) {
        return username.equals(storedUsername) && password.equals(storedPassword);
    }

    // Status message
    public String returnLoginStatus(boolean status) {
        return status ? "Welcome, login successful." : "Username or password incorrect.";
    }

    // Password validation helper
    private boolean checkPasswordComplexity(String password) {

        if (password.length() < 8) return false;

        boolean upper = false;
        boolean digit = false;
        boolean special = false;

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) upper = true;
            else if (Character.isDigit(c)) digit = true;
            else if (!Character.isLetterOrDigit(c)) special = true;
        }

        return upper && digit && special;
    }
}