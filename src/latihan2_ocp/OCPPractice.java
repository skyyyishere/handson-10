package latihan2_ocp;

import latihan2_ocp.bad.BadNotificationService;
import latihan2_ocp.good.*;

import java.util.Arrays;

public class OCPPractice {

    public static void main(String[] args) {

        System.out.println("=== BAD OCP Example ===");
        BadNotificationService bad = new BadNotificationService();
        bad.sendNotification("email", "john@example.com", "Hello from BAD service");
        bad.sendNotification("sms", "08123456789", "Hello from BAD service");
        bad.sendNotification("whatsapp", "08123456789", "This will fail because BAD service requires modification");

        System.out.println("\n=== GOOD OCP Example ===");

        // gunting phone, email
        NotificationSender email = new EmailSender();
        NotificationSender sms = new SmsSender();

        NotificationService goodService =
                new NotificationService(Arrays.asList(email, sms));

        goodService.sendNotification("Hello from GOOD service", "john@example.com");
    }
}
