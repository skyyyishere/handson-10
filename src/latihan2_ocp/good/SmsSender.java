package latihan2_ocp.good;

public class SmsSender implements NotificationSender {

    @Override
    public void send(String recipient, String message) {
        System.out.println("[GOOD] Sending SMS to " + recipient + ": " + message);
    }
}
