// Name: Emmanuel Asiamah Essel | Student ID: 22476514 | Question 4
public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        String email = getRecipient();
        if (email == null) {
            return false;
        }
        int atIndex = email.indexOf('@');
        int dotIndex = email.indexOf('.', atIndex);
        if (atIndex > 0 && dotIndex > atIndex + 1 && dotIndex < email.length() - 1) {
            return true;
        }
        return false;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return "[Email] Scheduled to " + getRecipient() + " at " + dateTime;
    }
}
