public class CheckAccount {

    public static void checkGmail(String gmail) {
        if (gmail == null || gmail.isBlank()) {
            throw new IllegalArgumentException("Email cannot be empty.");
        }
        int atIndex = gmail.indexOf('@');
        if (atIndex <= 0 || !gmail.endsWith("@gmail.com")) {
            throw new IllegalArgumentException("Email must be a valid @gmail.com address.");
        }
    }

    public static void checkUniqueEmail(String email, User[] users) {
        if (email == null || users == null) {
            return;
        }
        for (User user : users) {
            if (user == null || user.getEmail() == null) {
                continue;
            }
            if (user.getEmail().equalsIgnoreCase(email)) {
                throw new IllegalArgumentException("Email is already taken: " + email);
            }
        }
    }

    public static void checkPassword(String password) {
        if (password == null || password.isBlank()) {
            throw new IllegalArgumentException("Password cannot be empty.");
        }
        if (password.length() < 6) {
            throw new IllegalArgumentException("Password must be at least 6 characters long.");
        }
        if (password.contains(" ")) {
            throw new IllegalArgumentException("Password must not contain spaces.");
        }
    }
}