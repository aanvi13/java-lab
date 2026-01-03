public class IncomingPhoneCall extends PhoneCall {
    // Note: The rate for an Incoming Call is fixed at 0.02
    private static final double RATE = 0.02;

    // Constructor passes the phone number to the parent and sets the price/rate
    public IncomingPhoneCall(String phoneNumber) {
        super(phoneNumber);
        super.setPrice(RATE); // Set the rate in the parent's price field
    }

    // Implementation of abstract method
    @Override
    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    // Implementation of abstract method (returns the rate/price per minute)
    @Override
    public double getPrice() {
        return this.price; // This is the RATE
    }

    // Implementation of abstract method
    @Override
    public void displayCallDetails() {
        System.out.println("\n--- Incoming Phone Call ---");
        System.out.println("Phone Number: " + getPhoneNumber());
        System.out.println("Rate (Price per min): Rs." + String.format("%.2f", getPrice()));
        System.out.println("Time of Call: N/A (Price is the same as the rate)");
        System.out.println("Total Cost: Rs." + String.format("%.2f", getPrice()));
    }
}