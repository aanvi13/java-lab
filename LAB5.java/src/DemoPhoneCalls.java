public class DemoPhoneCalls {
    public static void main(String[] args) {

        System.out.println("--- Lab Assignment 5.a: Demonstration ---");

        // 1. Create an IncomingPhoneCall object
        IncomingPhoneCall incoming = new IncomingPhoneCall("9876543210");
        incoming.displayCallDetails();

        // 2. Create an OutgoingPhoneCall object (3.5 minutes)
        OutgoingPhoneCall outgoing = new OutgoingPhoneCall("1234567890", 3.5);
        outgoing.displayCallDetails();

        // 3. Demonstrate abstract class capabilities (Polymorphism)
        System.out.println("\n--- Polymorphism Check ---");
        PhoneCall callRef = outgoing;
        System.out.println("Rate via PhoneCall reference: Rs." + String.format("%.2f", callRef.getPrice()));
    }
}
