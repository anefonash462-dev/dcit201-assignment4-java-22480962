// Name: ANEFO NASH
// Student ID: 22480962
// Question 4: Abstraction (Student Notification Service) - test program

public class NotificationTest {

    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        // A message longer than 160 characters (so it costs more than one part).
        String longMessage = "Please check the student portal for the updated exam timetable. "
                .repeat(4).trim();
        System.out.println("Long SMS length: " + longMessage.length() + " characters");
        System.out.println();

        // One of each type
        service.add(new SmsNotification("0241234567", "Lectures resume on Monday."));
        service.add(new EmailNotification("ama.mensah@st.ug.edu.gh", "Your results are ready."));
        service.add(new PushNotification("tok_8f3a9c2b1d77", "New message from the registry."));

        // Long SMS
        service.add(new SmsNotification("0559876543", longMessage));

        // Invalid recipients, one for each channel
        service.add(new SmsNotification("12345", "This SMS has a bad number."));
        service.add(new EmailNotification("not-an-email", "This email has a bad address."));
        service.add(new PushNotification("abc", "This push has a bad token."));

        System.out.println("--- sendAll() ---");
        double total = service.sendAll();
        System.out.printf("%nTotal cost of valid notifications: GHS %.2f%n", total);

        System.out.println("\n--- scheduleAll() ---");
        int scheduled = service.scheduleAll("2026-12-22 08:00");
        System.out.println("Scheduled: " + scheduled);
    }
}