class NotificationFactory {

    public static NotificationTemplate createNotification(
            String type,
            String channel,
            boolean withLogging,
            boolean withRetry,
            boolean withEncryption,
            String priority) {

        System.out.println("\n[FACTORY] Creating notification");
        System.out.println("[FACTORY] Type: " + type + ", Channel: " + channel);

        // Create base strategy
        NotificationStrategy strategy = createStrategy(channel);

        // Apply decorators
        strategy = applyDecorators(strategy, withLogging, withRetry, withEncryption, priority);

        // Create template
        NotificationTemplate template = createTemplate(type, strategy);

        System.out.println("[FACTORY] Notification created\n");
        return template;
    }

    private static NotificationStrategy createStrategy(String channel) {
        switch (channel.toLowerCase()) {
            case "email": return new EmailStrategy();
            case "sms": return new SMSStrategy();
            case "push": return new PushStrategy();
            case "slack": return new SlackStrategy();
            default: return new EmailStrategy();
        }
    }

    private static NotificationStrategy applyDecorators(
            NotificationStrategy strategy,
            boolean withLogging,
            boolean withRetry,
            boolean withEncryption,
            String priority) {

        if (withEncryption) {
            System.out.println("[FACTORY] Adding encryption");
            strategy = new EncryptionDecorator(strategy);
        }

        if (priority != null && !priority.isEmpty()) {
            System.out.println("[FACTORY] Adding priority: " + priority);
            strategy = new PriorityDecorator(strategy, priority);
        }

        if (withRetry) {
            System.out.println("[FACTORY] Adding retry logic");
            strategy = new RetryDecorator(strategy, 3);
        }

        if (withLogging) {
            System.out.println("[FACTORY] Adding logging");
            strategy = new LoggingDecorator(strategy);
        }

        return strategy;
    }

    private static NotificationTemplate createTemplate(String type, NotificationStrategy strategy) {
        switch (type.toLowerCase()) {
            case "alert": return new AlertNotificationTemplate(strategy);
            case "reminder": return new ReminderNotificationTemplate(strategy);
            case "marketing": return new MarketingNotificationTemplate(strategy);
            default: return new AlertNotificationTemplate(strategy);
        }
    }
}