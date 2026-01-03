public abstract class PhoneCall {
    protected String phoneNumber;
    protected double price; // Price per minute, set in child classes

    // Constructor required to set phone number and price to 0.0 (as specified)
    public PhoneCall(String phoneNumber) {
        this.phoneNumber = phoneNumber;
        this.price = 0.0;
    }

    // Setter for price (required by assignment)
    public void setPrice(double price) {
        this.price = price;
    }

    // --- Abstract Methods (Must be implemented by child classes) ---

    // Returns the phone number
    public abstract String getPhoneNumber();

    // Returns the price of the call (price per minute)
    public abstract double getPrice();

    // Displays information about the call (phone number, rate, and total cost)
    public abstract void displayCallDetails();
}