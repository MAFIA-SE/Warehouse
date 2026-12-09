import java.util.Arrays;

public class AuthManager {

    public static User[] register(
            User[] users,
            String firstName,
            String lastName,
            String email,
            String gender,
            String password
    ) {
        CheckAccount.checkUniqueEmail(email, users);
        User newUser = new User(firstName, lastName, email, gender, password);

        User[] base = (users == null) ? new User[0] : users;
        User[] updated = Arrays.copyOf(base, base.length + 1);
        updated[updated.length - 1] = newUser;
        return updated;
    }

    public static User login(User[] users, String email, String password) {
        if (users == null || users.length == 0) {
            throw new IllegalArgumentException("No registered users yet.");
        }
        if (email == null || email.isBlank() || password == null) {
            throw new IllegalArgumentException("Email and password are required.");
        }

        for (User user : users) {
            if (user == null || user.getEmail() == null || user.getPassword() == null) {
                continue;
            }
            if (user.getEmail().equalsIgnoreCase(email.trim()) && user.getPassword().equals(password)) {
                return user;
            }
        }

        throw new IllegalArgumentException("Invalid email or password.");
    }
}