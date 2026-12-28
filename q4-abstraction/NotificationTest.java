// Mohammed Mubarak Abdul-Nasir, 22439622, Question 4 - Abstraction

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0244123456",
                "Reminder: Register your courses before the deadline on Friday."));
        service.add(new EmailNotification("student@ug.edu.gh",
                "Your exam timetable is now available on the portal."));
        service.add(new PushNotification("tok_abc123xyz",
                "New announcement posted."));
        service.add(new SmsNotification("12345",
                "Invalid recipient test message."));
        service.add(new SmsNotification("0201234567",
                "This is a long message that goes beyond one hundred and sixty characters to "
                        + "test how the cost is calculated when a message spans more than one SMS "
                        + "segment, which should round up to two segments total."));

        System.out.println();
        double totalCost = service.sendAll();
        System.out.printf("%nTotal cost of valid notifications: GHS %.2f%n", totalCost);

        System.out.println();
        service.scheduleAll("2026-12-30 09:00");
    }
}
