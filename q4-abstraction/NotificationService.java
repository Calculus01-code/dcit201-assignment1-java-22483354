
/*
 * Name: Ofei Alexander Kwasi
 * Student ID: 22483354
 * Question 4: Abstraction
 */

import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    private List<Notification> notifications;

    public NotificationService() {
        notifications = new ArrayList<>();
    }

    public void add(Notification notification) {
        if (notification != null) {
            notifications.add(notification);
        }
    }

    public double sendAll() {

        double totalCost = 0;

        System.out.println("\nSENDING NOTIFICATIONS:");

        for (Notification notification : notifications) {

            System.out.println(notification.send());

            if (notification.isValidRecipient()) {
                totalCost += notification.getCost();
            }
        }

        return totalCost;
    }

    public void scheduleAll(String dateTime) {

        System.out.println("\nSCHEDULING NOTIFICATIONS:");

        for (Notification notification : notifications) {

            if (notification.isValidRecipient()
                    && notification instanceof Schedulable) {

                Schedulable schedulable =
                    (Schedulable) notification;

                System.out.println(
                    schedulable.schedule(dateTime)
                );
            }
        }
    }
}
