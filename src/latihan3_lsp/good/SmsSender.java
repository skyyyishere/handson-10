package latihan3_lsp.good;

// Implementation yang FOLLOWS contract
public class SmsSender extends NotificationSender {

    public SmsSender() {
        super("SmsSender");
    }

    @Override
    public boolean send(String recipient, String message) {
        if (recipient == null || message == null) {
            return false;
        }
        System.out.println("[SmsSender] ✓ Notification sent to: " + recipient);
        return true;
    }
}
