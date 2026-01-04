class EncryptionDecorator extends NotificationDecorator {
    public EncryptionDecorator(NotificationStrategy strategy) {
        super(strategy);
    }

    @Override
    public void send(String recipient, String message) {
        System.out.println("[ENCRYPTION] Encrypting message");
        String encryptedMessage = "ENCRYPTED[" + message + "]";
        wrapped.send(recipient, encryptedMessage);
    }
}