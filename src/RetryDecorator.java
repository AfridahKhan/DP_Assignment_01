class RetryDecorator extends NotificationDecorator {
    private int maxRetries;

    public RetryDecorator(NotificationStrategy strategy, int maxRetries) {
        super(strategy);
        this.maxRetries = maxRetries;
    }

    @Override
    public void send(String recipient, String message) {
        System.out.println("[RETRY] Maximum retry attempts: " + maxRetries);

        for (int attempt = 1; attempt <= maxRetries; attempt++) {
            try {
                System.out.println("[RETRY] Attempt " + attempt);
                wrapped.send(recipient, message);
                System.out.println("[RETRY] Success on attempt " + attempt);
                return;
            } catch (Exception e) {
                System.out.println("[RETRY] Attempt " + attempt + " failed");
            }
        }
        System.out.println("[RETRY] All attempts exhausted");
    }
}