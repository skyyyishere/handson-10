package latihan3_lsp.bad;

// Parent class untuk semua notification sender (bad package)
// Catatan: nama kelas bad sesuai permintaan (prefix Bad)
public abstract class BadNotificationSender {
    protected String senderName;

    public BadNotificationSender(String senderName) {
        this.senderName = senderName;
    }

    // Method yang HARUS diimplementasikan oleh subclass
    // Kontrak di sini kurang jelas pada contoh bad -> sehingga subclass boleh melempar exception
    public abstract boolean send(String recipient, String message);

    public String getType() {
        return senderName;
    }
}
