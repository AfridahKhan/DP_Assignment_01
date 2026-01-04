class PushStrategy implements NotificationStrategy {
    @Override
    public void send(String recipient, String message) {
        System.out.println("Sending PUSH notification to " + recipient);
        System.out.println("Message: " + message);
    }
}