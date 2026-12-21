// Name: ANEFO NASH
// Student ID: 22480962
// Question 4: Abstraction (Student Notification Service)

public abstract class Notification {

    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    // Each channel decides these for itself.
    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    // final: the steps of sending are fixed, and no subclass can change them.
    // Subclasses only supply the channel-specific parts above.
    public final String send() {
        if (!isValidRecipient()) {
            return "FAILED [" + getChannel() + "]: invalid recipient '" + recipient + "'";
        }
        String preview = message.length() > 30
                ? message.substring(0, 30) + "..."
                : message;
        return String.format("SENT [%s] to %s | \"%s\" | Cost: GHS %.2f",
                getChannel(), recipient, preview, getCost());
    }
}