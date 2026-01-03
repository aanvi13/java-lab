// Q6.c: New package definition
package com.sau.text;

// Q6.c: Import the RealEstateListing class from the other package
import com.sau.realestate.*;

public class PackageTester {

    public static void main(String[] args) {
        System.out.println("\n--- Lab Assignment 6.c: Package Functionality Test ---");

        // Create an object of RealEstateListing, which is from the imported package
        RealEstateListing remoteListing = new RealEstateListing(
                205,
                875500.00,
                "789 Pine Avenue, Apt 2C",
                1850
        );

        System.out.println("Successfully accessed RealEstateListing from 'com.sau.realestate':");
        remoteListing.display();

        System.out.println("\nPackage access confirmed using 'import com.sau.realestate.*'.");
    }
}