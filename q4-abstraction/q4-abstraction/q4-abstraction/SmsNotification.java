
// Name: Marilyn Dziedzorm Ayitey
// Student ID: 22465498
// Question 4: Abstraction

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
        return getRecipient().matches("0[0-9]{9}");
    }

    @Override
    public double getCost() {
        int length = getMessage().length();
        int parts = (length + 159) / 160;

        return parts * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS scheduled for " + dateTime;
    }
}
