class LoggingDecorator extends NotificationDecorator {
    public LoggingDecorator(NotificationStrategy strategy) {
        super(strategy);
    }

    @Override
    public void send(String recipient, String message) {
        System.out.println("[LOG] Starting notification send at " + System.currentTimeMillis());
        wrapped.send(recipient, message);
        System.out.println("[LOG] Notification send completed");
    }
}