class PriorityDecorator extends NotificationDecorator {
    private String priority;

    public PriorityDecorator(NotificationStrategy strategy, String priority) {
        super(strategy);
        this.priority = priority;
    }

    @Override
    public void send(String recipient, String message) {
        System.out.println("[PRIORITY] Priority level: " + priority);
        String priorityMessage = "[" + priority + "] " + message;
        wrapped.send(recipient, priorityMessage);
    }
}