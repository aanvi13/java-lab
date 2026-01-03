// Q6.c: Adding the required package declaration
package com.sau.realestate;

public class RealEstateListing {

    private int listingNumber;
    private double price;
    // houseData is an instance of the inner class
    private HouseData houseData;

    // Constructor for the Outer Class
    public RealEstateListing(int num, double price, String address, int sqFt) {
        this.listingNumber = num;
        this.price = price;
        // Instantiates the inner class object here
        this.houseData = new HouseData(address, sqFt);
    }

    // Display method for the Outer Class
    public void display() {
        System.out.println("Listing number #" + listingNumber + " Selling for $" + String.format("%.2f", price));
        System.out.println("Address: " + houseData.streetAddress);
        System.out.println(houseData.squareFeet + " square feet");
    }

    // Q6.a: Inner Class Definition (private)
    private class HouseData {
        private String streetAddress;
        private int squareFeet;

        // Constructor for the Inner Class
        public HouseData(String address, int sqFt) {
            streetAddress = address;
            squareFeet = sqFt;
        }
    }
}