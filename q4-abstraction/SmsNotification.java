// Name: Emmanuel Asiamah Essel | Student ID: 22476514 | Question 4
public class SmsNotification extends Notification implements Schedulable {
    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        String phone = getRecipient();
        if (phone == null || phone.length() != 10 || phone.charAt(0) != '0') {
            return false;
        }
        for (int i = 0; i < phone.length(); i++) {
            if (!Character.isDigit(phone.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public double getCost() {
        int len = getMessage().length();
        if (len == 0) {
            return 0.05;
        }
        int parts = (int) Math.ceil(len / 160.0);
        return parts * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "[SMS] Scheduled to " + getRecipient() + " at " + dateTime;
    }
}
