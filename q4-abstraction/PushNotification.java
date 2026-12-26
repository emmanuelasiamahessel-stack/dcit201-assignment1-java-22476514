// Name: Emmanuel Asiamah Essel | Student ID: 22476514 | Question 4
public class PushNotification extends Notification {
    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Push";
    }

    @Override
    public boolean isValidRecipient() {
        String token = getRecipient();
        if (token != null && token.startsWith("tok_") && token.length() >= 12) {
            return true;
        }
        return false;
    }

    @Override
    public double getCost() {
        return 0.0;
    }
}
