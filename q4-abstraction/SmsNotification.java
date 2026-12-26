
/*
 * Name: Ofei Alexander Kwasi
 * Student ID: 22483354
 * Question 4: Abstraction
 */

public class SmsNotification extends Notification
        implements Schedulable {

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null
                && getRecipient().matches("0[0-9]{9}");
    }

    @Override
    public double getCost() {
        int length = getMessage().length();

        int units = (length + 159) / 160;

        return units * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        if (!isValidRecipient()) {
            return "Cannot schedule SMS: Invalid recipient.";
        }

        return "SMS scheduled for " + dateTime
                + " to " + getRecipient();
    }
}
