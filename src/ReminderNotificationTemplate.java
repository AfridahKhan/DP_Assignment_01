class ReminderNotificationTemplate extends NotificationTemplate {
    private NotificationStrategy strategy;

    public ReminderNotificationTemplate(NotificationStrategy strategy) {
        this.strategy = strategy;
    }

    @Override
    protected NotificationStrategy getStrategy() {
        return strategy;
    }

    @Override
    protected void prepareMessage(String message) {
        System.out.println("Step 2: Preparing REMINDER notification");
        super.prepareMessage(message);
    }
}