package latihan2_ocp.bad;

public class BadNotificationService {

    public void sendNotification(String type, String recipient, String message) {

        if (type.equals("email")) {
            System.out.println("[BAD] Sending EMAIL to " + recipient + ": " + message);
        }
        else if (type.equals("sms")) {
            System.out.println("[BAD] Sending SMS to " + recipient + ": " + message);
        }
        else {
            System.out.println("[BAD] Unknown notification type: " + type);
        }
    }
}
