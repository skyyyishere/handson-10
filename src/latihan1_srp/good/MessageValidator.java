package latihan1_srp.good;

public class MessageValidator {

    public boolean validate(String message) {
        System.out.println("[GOOD] Validating message...");
        return message != null && !message.isBlank();
    }
}
