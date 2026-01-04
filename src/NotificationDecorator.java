abstract class NotificationDecorator implements NotificationStrategy {
    protected NotificationStrategy wrapped;

    public NotificationDecorator(NotificationStrategy strategy) {
        this.wrapped = strategy;
    }

    @Override
    public void send(String recipient, String message) {
        wrapped.send(recipient, message);
    }
}