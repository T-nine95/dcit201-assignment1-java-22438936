// Dennis Adorku
// 22438936
// q4

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        // Valid SMS
        service.add(new SmsNotification(
                "0241234567",
                "Your registration is confirmed."
        ));

        // Valid Email
        service.add(new EmailNotification(
                "student@example.com",
                "Your course registration details are ready."
        ));

        // Valid Push notification
        service.add(new PushNotification(
                "tok_12345678",
                "You have a new app notification."
        ));

        // Invalid SMS recipient
        service.add(new SmsNotification(
                "12345",
                "This recipient is invalid."
        ));

        // SMS longer than 160 characters
        service.add(new SmsNotification(
                "0241234567",
                "This is a very long SMS message that is longer than one hundred and sixty characters. Add enough text to ensure it exceeds one hundred and sixty characters and therefore costs more than GHS 0.05 to send."
        ));

        System.out.println("NOTIFICATION RESULTS");
        System.out.println("-------------------------");

        double totalCost = service.sendAll();

        System.out.println("\nTotal notification cost: GHS "
                + String.format("%.2f", totalCost));

        System.out.println("\nSCHEDULED NOTIFICATIONS");
        System.out.println("-------------------------");

        service.scheduleAll("2026-12-30 09:00");
    }
}