class AlertNotificationTemplate extends NotificationTemplate {
    private NotificationStrategy strategy;

    public AlertNotificationTemplate(NotificationStrategy strategy) {
        this.strategy = strategy;
    }

    @Override
    protected NotificationStrategy getStrategy() {
        return strategy;
    }

    @Override
    protected void prepareMessage(String message) {
        System.out.println("Step 2: Preparing ALERT notification");
        super.prepareMessage(message);
    }
}