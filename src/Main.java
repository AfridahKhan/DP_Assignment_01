//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("===========================================");
        System.out.println("NOTIFICATION SYSTEM DEMONSTRATION");
        System.out.println("===========================================");

        // Example 1: Simple alert via email
        System.out.println("\nEXAMPLE 1: Simple Alert");
        System.out.println("-------------------------------------------");
        NotificationTemplate alert1 = NotificationFactory.createNotification(
                "alert", "email", false, false, false, null
        );
        alert1.sendNotification("admin@company.com", "Server CPU usage at 95%");


        // Example 2: Marketing notification with logging and retry
        System.out.println("\nEXAMPLE 2: Marketing with Features");
        System.out.println("-------------------------------------------");
        NotificationTemplate marketing = NotificationFactory.createNotification(
                "marketing", "sms", true, true, false, "LOW"
        );
        marketing.sendNotification("+1234567890", "50% OFF Limited time offer");


        // Example 3: Critical alert with all features
        System.out.println("\nEXAMPLE 3: Critical Secure Alert");
        System.out.println("-------------------------------------------");
        NotificationTemplate alert2 = NotificationFactory.createNotification(
                "alert", "slack", true, true, true, "CRITICAL"
        );
        alert2.sendNotification("#security-team", "Potential security breach detected");


        // Example 4: Reminder via push
        System.out.println("\nEXAMPLE 4: Reminder");
        System.out.println("-------------------------------------------");
        NotificationTemplate reminder = NotificationFactory.createNotification(
                "reminder", "push", true, false, false, "MEDIUM"
        );
        reminder.sendNotification("user123", "Meeting starts in 15 minutes");


        System.out.println("\n===========================================");
        System.out.println("DEMONSTRATION COMPLETE");
        System.out.println("===========================================");
    }
}