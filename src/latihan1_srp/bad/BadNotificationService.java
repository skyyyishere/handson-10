package latihan1_srp.bad;

public class BadNotificationService {

    public void sendNotification(String message, String type, String target) {

        System.out.println("[BAD] Validating message...");
        System.out.println("[BAD] Formatting message...");

        if (type.equals("EMAIL")) {
            System.out.println("[BAD] Sending EMAIL to " + target + ": " + message);
        } else if (type.equals("SMS")) {
            System.out.println("[BAD] Sending SMS to " + target + ": " + message);
        }

        System.out.println("[BAD] Logging notification...");
        System.out.println("[BAD] Saving to database...");
    }
}
