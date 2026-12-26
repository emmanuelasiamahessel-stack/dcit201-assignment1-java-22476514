// Name: Emmanuel Asiamah Essel | Student ID: 22476514 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longSms = "Reminder: DCIT 201 Assignment 1 is due this Friday. Please ensure your public GitHub repository is properly structured and the ZIP archive is uploaded to Sakai before the deadline.";

        service.add(new SmsNotification("0241234567", longSms));
        service.add(new EmailNotification("student@ug.edu.gh", "Your exam timetable has been published."));
        service.add(new PushNotification("tok_9876543210ab", "New lecture slides uploaded."));
        service.add(new SmsNotification("02412", "This should fail due to invalid phone number."));

        System.out.println("--- Sending All Notifications ---");
        double total = service.sendAll();
        System.out.printf("Total Cost of Valid Notifications: GHS %.2f%n", total);

        System.out.println("\n--- Scheduling Valid Schedulable Notifications ---");
        service.scheduleAll("2026-12-25 09:00");
    }
}
