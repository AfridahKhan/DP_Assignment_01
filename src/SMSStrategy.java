class SMSStrategy implements NotificationStrategy {
    @Override
    public void send(String recipient, String message) {
        System.out.println("Sending SMS to " + recipient);
        System.out.println("Message: " + message);
    }
}
