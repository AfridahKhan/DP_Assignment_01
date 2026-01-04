class SlackStrategy implements NotificationStrategy {
    @Override
    public void send(String recipient, String message) {
        System.out.println("Sending SLACK message to " + recipient);
        System.out.println("Message: " + message);
    }
}