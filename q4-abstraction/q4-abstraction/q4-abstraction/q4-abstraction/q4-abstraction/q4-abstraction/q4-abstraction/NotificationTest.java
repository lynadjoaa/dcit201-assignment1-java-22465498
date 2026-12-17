
// Name: Marilyn Dziedzorm Ayitey
// Student ID: 22465498
// Question 4: Abstraction

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service =
                new NotificationService();

        String longMessage = "This is a long SMS notification message "
                + "that contains more than one hundred and sixty "
                + "characters to test the SMS charging system "
                + "and message preview functionality.";

        service.add(new SmsNotification(
                "0241234567", longMessage));

        service.add(new EmailNotification(
                "student@example.com",
                "Your registration was successful."));

        service.add(new PushNotification(
                "tok_12345678",
                "You have a new notification."));

        service.add(new SmsNotification(
                "12345",
                "This is an invalid phone number."));

        System.out.println("NOTIFICATION SERVICE");
        System.out.println("==============================");

        double totalCost = service.sendAll();

        System.out.println("------------------------------");

        System.out.printf("Total Cost: GHS %.2f%n", totalCost);

        System.out.println("------------------------------");

        System.out.println("SCHEDULING NOTIFICATIONS");

        service.scheduleAll("2026-12-20 10:00 AM");
    }
}
