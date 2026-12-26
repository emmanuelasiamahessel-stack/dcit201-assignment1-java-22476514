// Name: Emmanuel Asiamah Essel | Student ID: 22476514 | Question 4
import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private List<Notification> notifications = new ArrayList<Notification>();

    public void add(Notification n) {
        notifications.add(n);
    }

    public double sendAll() {
        double totalCost = 0.0;
        for (int i = 0; i < notifications.size(); i++) {
            Notification n = notifications.get(i);
            System.out.println(n.send());
            if (n.isValidRecipient()) {
                totalCost = totalCost + n.getCost();
            }
        }
        return totalCost;
    }

    public void scheduleAll(String dateTime) {
        for (int i = 0; i < notifications.size(); i++) {
            Notification n = notifications.get(i);
            if (n.isValidRecipient() && n instanceof Schedulable) {
                Schedulable s = (Schedulable) n;
                System.out.println(s.schedule(dateTime));
            }
        }
    }
}
