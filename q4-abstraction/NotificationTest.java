
/*
 * Name: Ofei Alexander Kwasi
 * Student ID: 22483354
 * Question 4: Abstraction
 */

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        // Valid SMS notification
        SmsNotification sms = new SmsNotification(
            "0241234567",
            "Your registration was successful. Welcome to the university!"
        );

        // Long SMS notification (more than 160 characters)
        String longMessage =
            "Dear student, this is an important announcement from the faculty. "
            + "Please ensure that you attend all your scheduled lectures and "
            + "complete your assignments before the submission deadlines. "
            + "Thank you for your cooperation.";

        SmsNotification longSms = new SmsNotification(
            "0592923883",
            longMessage
        );

        // Valid Email notification
        EmailNotification email = new EmailNotification(
            "akofei@st.ug.edu.gh",
            "Your examination timetable is now available."
        );

        // Valid Push notification
        PushNotification push = new PushNotification(
            "tok_1234567890",
            "You have received a new notification."
        );

        // Invalid Email notification
        EmailNotification invalidEmail = new EmailNotification(
            "invalid-email",
            "This notification should fail."
        );

        // Add notifications to the service
        service.add(sms);
        service.add(longSms);
        service.add(email);
        service.add(push);
        service.add(invalidEmail);

        // Send all notifications
        double totalCost = service.sendAll();

        // Print total cost
        System.out.println("\nTOTAL NOTIFICATION COST:");
        System.out.printf("GHS %.2f%n", totalCost);

        // Schedule valid notifications
        service.scheduleAll("2027-01-05 09:00 AM");

        System.out.println("\n======================================");
        System.out.println("   NOTIFICATION TEST COMPLETED");
        System.out.println("======================================");
    }
}
