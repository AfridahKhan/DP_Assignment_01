abstract class NotificationTemplate {
    // Template method - defines the algorithm structure
    public final void sendNotification(String recipient, String message) {
        System.out.println("\n--- Starting Notification Workflow ---");

        if (validateRecipient(recipient)) {
            prepareMessage(message);
            NotificationStrategy strategy = getStrategy();
            deliver(strategy, recipient, message);
            logDelivery(recipient);
            System.out.println("--- Workflow Complete ---\n");
        } else {
            System.out.println("Invalid recipient. Aborting.\n");
        }
    }

    private boolean validateRecipient(String recipient) {
        System.out.println("Step 1: Validating recipient: " + recipient);
        return recipient != null && !recipient.isEmpty();
    }

    protected void prepareMessage(String message) {
        System.out.println("Step 2: Preparing message");
    }

    protected abstract NotificationStrategy getStrategy();

    private void deliver(NotificationStrategy strategy, String recipient, String message) {
        System.out.println("Step 3: Delivering notification");
        strategy.send(recipient, message);
    }

    protected void logDelivery(String recipient) {
        System.out.println("Step 4: Logging delivery to " + recipient);
    }
}
