// Name: ANEFO NASH
// Student ID: 22480962
// Question 4: Abstraction (Student Notification Service)

import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    // The service only knows about Notification, never about SMS, email or push.
    private List<Notification> notifications = new ArrayList<>();

    public void add(Notification notification) {
        notifications.add(notification);
    }

    // Prints each result and returns the total cost of the valid notifications.
    public double sendAll() {
        double total = 0;
        for (Notification n : notifications) {
            System.out.println(n.send());
            if (n.isValidRecipient()) {
                total += n.getCost();
            }
        }
        return total;
    }

    // Schedules only the valid notifications that are Schedulable.
    // Returns how many were scheduled.
    public int scheduleAll(String dateTime) {
        int count = 0;
        for (Notification n : notifications) {
            if (n.isValidRecipient() && n instanceof Schedulable s) {
                System.out.println(s.schedule(dateTime));
                count++;
            }
        }
        return count;
    }
}