package latihan1_srp.good;

public class NotificationService {

    private final MessageValidator validator;
    private final MessageFormatter formatter;
    private final EmailSender emailSender;
    private final SmsSender smsSender;
    private final NotificationLogger logger;
    private final NotificationRepository repository;

    public NotificationService(
            MessageValidator validator,
            MessageFormatter formatter,
            EmailSender emailSender,
            SmsSender smsSender,
            NotificationLogger logger,
            NotificationRepository repository
    ) {
        this.validator = validator;
        this.formatter = formatter;
        this.emailSender = emailSender;
        this.smsSender = smsSender;
        this.logger = logger;
        this.repository = repository;
    }

    public void sendNotification(String message, String type, String target) {

        if (!validator.validate(message)) {
            System.out.println("[GOOD] Message invalid!");
            return;
        }

        String formatted = formatter.format(message);

        if (type.equals("EMAIL")) {
            emailSender.send(target, formatted);
        } else if (type.equals("SMS")) {
            smsSender.send(target, formatted);
        }

        logger.log("Notification sent to " + target);
        repository.save(formatted);
    }
}
