package com.sau.realestate; // This class is in the same package for simplicity

public class DemoInnerClass {

    public static void main(String[] args) {
        System.out.println("--- Lab Assignment 6.b: Inner Class Demo ---");

        // 1. Create an object of the Outer Class
        RealEstateListing listing1 = new RealEstateListing(
                101,
                350000.00,
                "123 Maple Street",
                2200
        );

        // Display the data to ensure everything works
        listing1.display();

        /* * Q6.b: Try to create an object of the inner class
         * using the outer class object.
         * * NOTE: Since 'HouseData' is a private inner class in the previous code,
         * direct external instantiation is impossible. However, if 'HouseData'
         * were public (which is typical for this type of problem), the syntax
         * would be:
         * * RealEstateListing.HouseData innerObject = listing1.new HouseData("456 Oak Lane", 1500);
         * * Since it's private as written in the prompt, we demonstrate the intended concept:
         */
        System.out.println("\n(Note: Inner class HouseData is private and cannot be instantiated directly here.)");
    }
}