// Name: REGINALD FIIFI OSEI-BONSU
// Student ID: 22492383
// Question 4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Lab starts at 2pm."));
        service.add(new EmailNotification("ama@st.ug.edu.gh",
                "Your assignment has been received by the department."));
        service.add(new PushNotification("tok_abc123456", "Results are out."));
        service.add(new SmsNotification("12345", "This number is invalid."));
        service.add(new EmailNotification("kofi.ug@edu", "No dot after the @ sign."));
        service.add(new PushNotification("tok_123", "Token is too short."));
        // "A".repeat(200) makes a 200-character message (2 SMS parts)
        service.add(new SmsNotification("0209876543", "A".repeat(200)));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2027-01-15 09:00");
    }
}
