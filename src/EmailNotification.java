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
