public class PushNotification extends Notification {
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
