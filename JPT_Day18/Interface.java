
interface MessageSender {
    void send(String message);
}

// Email implementation
class EmailSender implements MessageSender {
    public void send(String message) {
        System.out.println("Email sent: " + message);
    }
}

// SMS implementation
class SmsSender implements MessageSender {
    public void send(String message) {
        System.out.println("SMS sent: " + message);
    }
}

// Notification Service
class NotificationService {
    private final MessageSender sender;

    // Constructor Injection
    NotificationService(MessageSender sender) {
        this.sender = sender;
    }

    public void notifyUser(String message) {
        sender.send(message);
    }
}

// Main class
public class Interface {
    public static void main(String[] args) {

        // Using Email Sender
        MessageSender email = new EmailSender();
        NotificationService emailService =
                new NotificationService(email);

        emailService.notifyUser("Welcome to Java!");

        // Using SMS Sender
        MessageSender sms = new SmsSender();
        NotificationService smsService =
                new NotificationService(sms);

        smsService.notifyUser("Your OTP is 123456");
    }
}