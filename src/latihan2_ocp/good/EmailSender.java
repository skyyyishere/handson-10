package latihan2_ocp.good;

public class EmailSender implements NotificationSender {

    @Override
    public void send(String recipient, String message) {
        System.out.println("[GOOD] Sending EMAIL to " + recipient + ": " + message);
    }
}
