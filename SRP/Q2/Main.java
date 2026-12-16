// SRP – Practice Question 2
// Medium
// User Registration System
// Design a user registration system that performs the following operations:
// - Stores user ID, name, email and password.
// - Validates email and password (minimum eight characters).
// - Saves valid users to a simulated database.
// - Sends a registration confirmation email.
// - Coordinates the complete registration process.
// Requirements
// If the user provides invalid information, the system should not save the user or send a confirmation email.
// Expected output
// Validating user details...
// Validation successful
// User saved to database
// Confirmation email sent
// Registration successful

package SRP.Q2;

class User {
    private int userID;
    private String name;
    private String email;
    private String password;

    User(int userID, String name, String email, String password) {
        this.userID = userID;
        this.name = name;
        this.email = email;
        this.password = password;
    }

    public String getName() {
        return name;
    }
    public String getPassword(){
        return password;
    }
    public String getEmail(){
        return email;
    }
}

class Validater {
    public void ValidateUser(User u) {
        if (u.getPassword().length() < 8) {
            throw new IllegalArgumentException("password lenght should be minimum 8");
        }
        if (!u.getEmail().contains("@")) {
            throw new IllegalArgumentException("email should  contain @");
        }
    }
}

class UserRepository {
    void SaveToDB(User u) {
        System.out.println("user " + u.getName() + " data saved to db");
    }
}

class NotificationService {
    public void sendRegistrationConfirmation(User u) {
        System.out.println("registration completed");
    }
}

class RegistrationService {
    Validater v = new Validater(); // er can aloss only mantiain ref and call obj and pass from main
    UserRepository ur = new UserRepository();
    NotificationService n = new NotificationService();
    public void RegisterUser(User u) {
        v.ValidateUser(u);
        ur.SaveToDB(u);
        n.sendRegistrationConfirmation(u);
    }
}

public class Main {
    public static void main(String[] args) {
        RegistrationService r = new RegistrationService();
        User u = new User(1, "Sid", "sid@gmail.com", "123456789");
        r.RegisterUser(u);
    }
}
