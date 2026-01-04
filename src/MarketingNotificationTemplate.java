class MarketingNotificationTemplate extends NotificationTemplate {
    private NotificationStrategy strategy;

    public MarketingNotificationTemplate(NotificationStrategy strategy) {
        this.strategy = strategy;
    }

    @Override
    protected NotificationStrategy getStrategy() {
        return strategy;
    }

    @Override
    protected void prepareMessage(String message) {
        System.out.println("Step 2: Preparing MARKETING notification");
        super.prepareMessage(message);
    }
}