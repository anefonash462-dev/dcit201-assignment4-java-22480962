// Name: ANEFO NASH
// Student ID: 22480962
// Question 4: Abstraction (Student Notification Service)

public class SmsNotification extends Notification implements Schedulable {

    private static final double COST_PER_PART = 0.05;
    private static final int PART_LENGTH = 160;

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    // 10 digits, starting with 0
    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        return r != null && r.matches("0\\d{9}");
    }

    // GHS 0.05 for every 160 characters, or part of 160.
    // (length + 159) / 160 rounds up using whole-number arithmetic.
    @Override
    public double getCost() {
        int parts = (getMessage().length() + PART_LENGTH - 1) / PART_LENGTH;
        return parts * COST_PER_PART;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS to " + getRecipient() + " scheduled for " + dateTime;
    }
}