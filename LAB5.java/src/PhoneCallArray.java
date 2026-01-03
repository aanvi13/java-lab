public class PhoneCallArray {
    public static void main(String[] args) {

        // Assign data to a mix of 10 IncomingPhoneCall and OutgoingPhoneCall objects
        // Use the abstract PhoneCall type for the array (Polymorphism)
        PhoneCall[] callArray = new PhoneCall[10];

        // Instantiate objects (Mixing both types)
        callArray[0] = new IncomingPhoneCall("8881");
        callArray[1] = new OutgoingPhoneCall("7772", 5.0); // 5 mins
        callArray[2] = new IncomingPhoneCall("9993");
        callArray[3] = new OutgoingPhoneCall("6664", 1.5); // 1.5 mins
        callArray[4] = new IncomingPhoneCall("5555");
        callArray[5] = new OutgoingPhoneCall("4446", 10.0); // 10 mins
        callArray[6] = new IncomingPhoneCall("3337");
        callArray[7] = new OutgoingPhoneCall("2228", 0.8); // 0.8 mins
        callArray[8] = new IncomingPhoneCall("1119");
        callArray[9] = new OutgoingPhoneCall("0000", 6.2); // 6.2 mins


        System.out.println("--- Lab Assignment 5.b: Phone Call Array Display ---");
        double totalRevenue = 0.0;

        // Use a for loop to display the data (Polymorphism in action)
        for (int i = 0; i < callArray.length; i++) {
            System.out.println("\n--- Call Record " + (i + 1) + " ---");

            // The method displayCallDetails() runs the correct version
            // (Incoming or Outgoing) based on the object's actual type.
            callArray[i].displayCallDetails();

            // Calculate Total Revenue based on type
            if (callArray[i] instanceof OutgoingPhoneCall) {
                // If it's outgoing, add the calculated total cost
                totalRevenue += ((OutgoingPhoneCall) callArray[i]).getTotalCost();
            } else {
                // If it's incoming, add the fixed rate (as per assignment logic)
                totalRevenue += callArray[i].getPrice();
            }
        }

        System.out.println("\n-------------------------------------------");
        System.out.println("Estimated Total Revenue from 10 Calls: Rs." + String.format("%.2f", totalRevenue));
    }
}
