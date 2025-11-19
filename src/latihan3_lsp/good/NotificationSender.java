package latihan3_lsp.good;

// Parent class dengan CLEAR CONTRACT
// Semua subclass HARUS follow contract ini
public abstract class NotificationSender {
    protected String senderName;

    public NotificationSender(String senderName) {
        this.senderName = senderName;
    }

    /*
     * Contract untuk method send():
     *
     * Precondition:
     * - recipient tidak boleh null
     * - message tidak boleh null
     *
     * Postcondition:
     * - Return true jika berhasil kirim notification
     * - Return false jika gagal (tidak boleh throw exception)
     *
     * Semua subclass harus memastikan tidak melempar exception.
     */
    public abstract boolean send(String recipient, String message);

    public String getType() {
        return senderName;
    }
}
