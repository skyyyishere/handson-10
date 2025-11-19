package latihan1_srp;

import latihan1_srp.bad.BadNotificationService;
import latihan1_srp.good.*;

public class SRPPractice {
    public static void main(String[] args) {
        /*
         * LATIHAN 1: SINGLE RESPONSIBILITY PRINCIPLE (SRP)
         */

        // ===== BAD PRACTICE =====
        System.out.println("=== BAD PRACTICE: Melanggar SRP ===\n");

        BadNotificationService badService = new BadNotificationService();
        badService.sendNotification("Hello World", "EMAIL", "user@example.com");

        System.out.println("\n--- Analisis Masalah ---");
        System.out.println("NotificationService memiliki terlalu banyak tanggung jawab:");
        System.out.println("1. Validasi");
        System.out.println("2. Format");
        System.out.println("3. Send EMAIL");
        System.out.println("4. Send SMS");
        System.out.println("5. Logging");
        System.out.println("6. Database Save");

        System.out.println("\n" + "=".repeat(60));

        // ===== GOOD PRACTICE =====
        System.out.println("\n=== GOOD PRACTICE: Mengikuti SRP ===\n");

        // dependency injection
        MessageValidator validator = new MessageValidator();
        MessageFormatter formatter = new MessageFormatter();
        EmailSender emailSender = new EmailSender();
        SmsSender smsSender = new SmsSender();
        NotificationLogger logger = new NotificationLogger();
        NotificationRepository repo = new NotificationRepository();

        NotificationService goodService = new NotificationService(
                validator, formatter, emailSender, smsSender, logger, repo);

        goodService.sendNotification("Hello World", "EMAIL", "user@example.com");
    }
}
