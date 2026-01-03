public class OutgoingPhoneCall extends PhoneCall {
    private double time; // Time of the call in minutes
    // Note: The rate for an Outgoing Call is fixed at 0.04
    private static final double RATE = 0.04;

    // Constructor requires both phone number and time
    public OutgoingPhoneCall(String phoneNumber, double time) {
        super(phoneNumber);
        this.time = time;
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

    // Calculates the total cost of the call
    public double getTotalCost() {
        return getPrice() * this.time;
    }

    // Implementation of abstract method
    @Override
    public void displayCallDetails() {
        System.out.println("\n--- Outgoing Phone Call ---");
        System.out.println("Phone Number: " + getPhoneNumber());
        System.out.println("Time of Call (Minutes): " + String.format("%.2f", this.time));
        System.out.println("Rate (Price per min): Rs." + String.format("%.2f", getPrice()));
        System.out.println("Total Cost: Rs." + String.format("%.2f", getTotalCost()));
    }
}
