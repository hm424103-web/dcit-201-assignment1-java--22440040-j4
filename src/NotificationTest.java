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
