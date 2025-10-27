package user;

import java.util.UUID;

public class User {

    private final UUID userId;
    private String email;
    private String status; // "Pending", "Active", "Disabled"

    public User(UUID userId, String email, String status) {
        this.userId = userId;
        this.email = email;
        this.status = status;
    }

    public void receiveNotification(String message) {
        System.out.println("Received notification: " + message);
    }

    // Getters/Setters for Testing
    public UUID getUserId() {
        return userId;
    }

    public String getEmail() {
        return email;
    }

    public String getStatus() {
        return status;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
