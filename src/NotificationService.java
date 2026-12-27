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
