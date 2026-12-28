// YajageeNakoja Samuel - 22483609 - Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longSms = "A".repeat(175);
        service.add(new SmsNotification("0241234567", longSms));
        service.add(new EmailNotification("student@ug.edu.gh", "Exam timetable is out."));
        service.add(new PushNotification("tok_device_987654", "New lecture slides uploaded."));
        service.add(new SmsNotification("12345", "Invalid number test"));

        double totalCost = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", totalCost);

        System.out.println("--- Scheduling ---");
        service.scheduleAll("2026-12-30 09:00");
    }
}
