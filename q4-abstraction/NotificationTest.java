// Name: Twum Caleb Samuel
// Student ID: 22464700
// Question: Q4-Abstraction

public class NotificationTest {

    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longMessage = "Exam reminder. ".repeat(12);

        service.add(new SmsNotification("0241234567", "Class starts at 8am"));
        service.add(new SmsNotification("0209876543", longMessage));
        service.add(new EmailNotification("ama@example.com", "Your results are ready"));
        service.add(new PushNotification("tok_12345678", "New assignment posted"));
        service.add(new SmsNotification("12345", "This one should fail"));

        double total = service.sendAll();
        System.out.println("Total cost: GHS " + String.format("%.2f", total));

        service.scheduleAll("2027-01-05 09:00");
    }
}