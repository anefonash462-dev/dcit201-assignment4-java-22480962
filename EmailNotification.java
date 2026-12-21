// Name: ANEFO NASH
// Student ID: 22480962
// Question 4: Abstraction (Student Notification Service)

public class EmailNotification extends Notification implements Schedulable {

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "EMAIL";
    }

    // contains an @ with a . somewhere after it
    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        if (r == null) {
            return false;
        }
        int at = r.indexOf('@');
        return at != -1 && r.indexOf('.', at) != -1;
    }

    @Override
    public double getCost() {
        return 0.0; // email is free
    }

    @Override
    public String schedule(String dateTime) {
        return "EMAIL to " + getRecipient() + " scheduled for " + dateTime;
    }
}