// Name: ANEFO NASH
// Student ID: 22480962
// Question 4: Abstraction (Student Notification Service)

// Extends Notification but does NOT implement Schedulable:
// push notifications cannot be scheduled.
public class PushNotification extends Notification {

    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "PUSH";
    }

    // starts with tok_ and is at least 12 characters long
    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        return r != null && r.startsWith("tok_") && r.length() >= 12;
    }

    @Override
    public double getCost() {
        return 0.0; // push is free
    }
}