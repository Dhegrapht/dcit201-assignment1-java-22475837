// ADJEI DEGRAFT - 22475837 - Question 4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Your assignment is due tomorrow at midnight."));
        service.add(new EmailNotification("student@university.edu.gh", "Please check your grades on Sakai."));
        service.add(new PushNotification("tok_abc123456789", "You have a new notice."));

        service.add(new SmsNotification("12345", "This phone number is invalid."));

        String longMessage = "This is a very long SMS message meant to go past one hundred and sixty characters so that it needs more than one segment to be billed correctly under the pricing rule for SMS notifications.";
        service.add(new SmsNotification("0209876543", longMessage));

        double totalCost = service.sendAll();
        System.out.println();
        System.out.println("Total cost of valid notifications: GHS " + String.format("%.2f", totalCost));

        System.out.println();
        service.scheduleAll("2026-12-24 09:00");
    }
}