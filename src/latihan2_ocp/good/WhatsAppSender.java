package latihan2_ocp.good;

public class WhatsAppSender implements NotificationSender {

    @Override
    public void send(String recipient, String message) {
        System.out.println("[GOOD] Sending WHATSAPP to " + recipient + ": " + message);
    }
}
