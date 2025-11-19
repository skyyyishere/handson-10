package latihan3_lsp.bad;

// Implementation yang MELANGGAR LSP
// Class ini throw exception padahal parent expect send() to work
public class BadReadOnlySender extends BadNotificationSender {

    public BadReadOnlySender() {
        super("READONLY");
    }

    @Override
    public boolean send(String recipient, String message) {
        // MASALAH: Throw exception - not following parent contract
        throw new UnsupportedOperationException("This sender is read-only!");
    }
}
