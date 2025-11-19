package latihan3_lsp;

import latihan3_lsp.bad.*;
import latihan3_lsp.good.*;

// Main practice untuk LSP
public class LSPPractice {
    public static void main(String[] args) {
        /*
         * LATIHAN 3: LISKOV SUBSTITUTION PRINCIPLE (LSP)
         *
         * (Deskripsi & tujuan sesuai dengan instruksi)
         */

        // ===== PART 1: BAD PRACTICE - Melanggar LSP =====
        System.out.println("=== BAD PRACTICE: Melanggar LSP ===\n");

        // Polymorphic code - menggunakan parent class reference (BadNotificationSender)
        BadNotificationSender sender1 = new BadEmailSender();
        BadNotificationSender sender2 = new BadReadOnlySender(); // PROBLEM!

        // Test sender1 (EmailSender)
        System.out.println("Testing EmailSender:");
        processNotification(sender1, "user@example.com", "Hello");

        // Test sender2 (ReadOnlySender)
        System.out.println("\nTesting ReadOnlySender:");
        try {
            processNotification(sender2, "user@example.com", "Hello");
        } catch (Exception e) {
            System.out.println("❌ Exception thrown: " + e.getClass().getSimpleName() +
                    ": " + e.getMessage());
            System.out.println("❌ Program crashed!");
        }

        System.out.println("\n--- Analisis Masalah ---");
        System.out.println("ReadOnlySender melanggar LSP karena:");
        System.out.println("1. Parent NotificationSender promise: bisa send notification");
        System.out.println("2. ReadOnlySender: throw exception instead");
        System.out.println("3. Cannot substitute parent class safely");
        System.out.println("4. Breaks polymorphic code");
        System.out.println("\nIni MELANGGAR LSP: subclass tidak bisa replace parent!");

        System.out.println("\n" + "=".repeat(70));

        // ===== PART 2: GOOD PRACTICE - Mengikuti LSP =====
        System.out.println("\n=== GOOD PRACTICE: Mengikuti LSP ===\n");

        System.out.println("Testing dengan semua implementation:");

        // Semua sender yang baik mengikuti kontrak: tidak melempar exception, return boolean
        NotificationSender goodSender1 = new EmailSender();
        NotificationSender goodSender2 = new SmsSender();

        // Semua sender bisa digunakan secara polymorphic dengan aman
        testSender(goodSender1, "user@example.com", "Hello");
        testSender(goodSender2, "081234567890", "Hello");

        System.out.println("\n--- Keuntungan Setelah Refactoring ---");
        System.out.println("✓ Predictable - Semua child class berperilaku sesuai ekspektasi");
        System.out.println("✓ Reliable - Tidak ada surprise behavior");
        System.out.println("✓ Interchangeable - Bisa ganti child class dengan aman");
        System.out.println("✓ Safe - Polymorphic code bekerja tanpa masalah");
    }

    // Helper method untuk demonstrasi polymorphic code (BAD)
    private static void processNotification(BadNotificationSender sender,
                                            String recipient, String message) {
        boolean success = sender.send(recipient, message);
        if (success) {
            System.out.println("✓ Notification sent successfully");
        } else {
            System.out.println("✗ Failed to send notification");
        }
    }

    // Helper method untuk GOOD (testing non-throwing contract)
    private static void testSender(NotificationSender sender,
                                   String recipient, String message) {
        boolean success = sender.send(recipient, message);
        if (success) {
            System.out.println("[" + sender.getType() + "] ✓ Notification sent to: " + recipient);
        } else {
            System.out.println("[" + sender.getType() + "] ✗ Failed to send to: " + recipient);
        }
    }
}
