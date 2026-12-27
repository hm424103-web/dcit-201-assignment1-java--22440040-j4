STUDENT NAME: HARUNA MOHAMMED
STUDENT ID : 22440040
REPOSITORY LINK : https://github.com/hm424103-web/dcit-201-assignment1-java--22440040-j4/new/main

public abstract class Notification {
    /*
     * STUDENT NAME : HARUNA MOHAMMED
     * STUDENT ID :  22440040
     * Q4 ABSTRACTION
     *
     *
     * */

    private final String recipient;
    private final String message;

    protected Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() { return recipient; }
    public String getMessage() { return message; }

    public abstract String getChannel();
    public abstract boolean isValidRecipient();
    public abstract double getCost();

    public final String send() {
        if (!isValidRecipient()) {
            return "Failed to send " + getChannel() + " notification: invalid recipient " + recipient;
        }
        String preview = message.length() > 30 ? message.substring(0, 30) + "..." : message;
        return String.format("Sent via %s to %s: %s (Cost: GHS %.2f)",
                getChannel(), recipient, preview, getCost());
    }
}


public class EmailNotification extends Notification implements Schedulable {
    /*
    * STUDENT NAME : HARUNA MOHAMMED
    * STUDENT ID :  22440040
    * Q4 ABSTRACTION
    *
    *
    * */
    public EmailNotification(String recipient, String message) { super(recipient, message); }
    @Override public String getChannel() { return "Email"; }
    @Override public boolean isValidRecipient() {
        if (getRecipient() == null) return false;
        int at = getRecipient().indexOf('@');
        return at > 0 && getRecipient().indexOf('.', at + 1) > at + 1
                && getRecipient().indexOf('.', at + 1) < getRecipient().length() - 1;
    }
    @Override public double getCost() { return 0.0; }
    @Override public String schedule(String dateTime) {
        return "Email to " + getRecipient() + " scheduled for " + dateTime;
    }
}


public class SmsNotification extends Notification implements Schedulable {
    /*
     * STUDENT NAME : HARUNA MOHAMMED
     * STUDENT ID :  22440040
     * Q4 ABSTRACTION
     *
     *
     * */
    public SmsNotification(String recipient, String message) { super(recipient, message); }
    @Override public String getChannel() { return "SMS"; }
    @Override public boolean isValidRecipient() { return getRecipient() != null && getRecipient().matches("0\\d{9}"); }
    @Override public double getCost() { return Math.ceil(getMessage().length() / 160.0) * 0.05; }
    @Override public String schedule(String dateTime) {
        return "SMS to " + getRecipient() + " scheduled for " + dateTime;
    }
}public class PushNotification extends Notification {
    /*
     * STUDENT NAME : HARUNA MOHAMMED
     * STUDENT ID :  22440040
     * Q4 ABSTRACTION
     *
     *
     * */
    public PushNotification(String recipient, String message) { super(recipient, message); }
    @Override public String getChannel() { return "Push"; }
    @Override public boolean isValidRecipient() {
        return getRecipient() != null && getRecipient().startsWith("tok_") && getRecipient().length() >= 12;
    }
    @Override public double getCost() { return 0.0; }
}
public class NotificationTest {
    /*
     * STUDENT NAME : HARUNA MOHAMMED
     * STUDENT ID :  22440040
     * Q4 ABSTRACTION
     *
     *
     * */
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "A short SMS reminder for the class."));
        service.add(new EmailNotification("student@example.com", "Your faculty notice is available."));
        service.add(new PushNotification("tok_1234567890", "A new app notice has arrived."));
        service.add(new SmsNotification("12345", "This notice has an invalid phone recipient."));
        service.add(new SmsNotification("0201234567", "This SMS is deliberately longer than 160 characters. "
                + "It continues with enough extra detail to exceed the first message segment and incur a second charge. "
                + "Please read the full notice carefully."));

        double totalCost = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", totalCost);
        service.scheduleAll("2026-12-28 09:00");
    }
}


  /*
   * STUDENT NAME : HARUNA MOHAMMED
   * STUDENT ID :  22440040
   * Q4 ABSTRACTION
   *
   *
   * */

public class NotificationService {
    private final List<Notification> notifications = new ArrayList<>();

    public void add(Notification notification) { notifications.add(notification); }

    public double sendAll() {
        double totalCost = 0.0;
        for (Notification notification : notifications) {
            System.out.println(notification.send());
            if (notification.isValidRecipient()) totalCost += notification.getCost();
        }
        return totalCost;
    }

    public void scheduleAll(String dateTime) {
        for (Notification notification : notifications) {
            if (notification.isValidRecipient() && notification instanceof Schedulable) {
                System.out.println(((Schedulable) notification).schedule(dateTime));
            }
        }
    }
}



