package latihan3_lsp.good;

// Implementation yang FOLLOWS contract
public class EmailSender extends NotificationSender {

    public EmailSender() {
        super("EmailSender");
    }

    @Override
    public boolean send(String recipient, String message) {
        if (recipient == null || message == null) {
            return false;
        }
        System.out.println("[EmailSender] ✓ Notification sent to: " + recipient);
        return true;
    }
}
