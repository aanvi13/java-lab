import java.util.Scanner;

public class BookManager {

    public static void main(String[] args) {
        // a. Create at least 8 objects of Book in an array.
        Book[] library = new Book[8];


        System.out.println("Initializing the Book Library...");
        library[0] = new Book("The Java Fundamentals", "Joshua Bloch", "978-0134685991", 45.00, "Programming");
        library[1] = new Book("The Great Gatsby", "F. Scott Fitzgerald", "978-0743273565", 10.50, "Fiction");
        library[2] = new Book("Educated", "Tara Westover", "978-0399590504", 18.99, "Autobiography");
        library[3] = new Book("Effective Java", "Joshua Bloch", "978-0134685991", 55.00, "Programming");
        library[4] = new Book("To Kill a Mockingbird", "Harper Lee", "978-0061120084", 12.00, "Fiction");
        library[5] = new Book("The Code Book", "Simon Singh", "978-0385495325", 22.50, "Science");

        library[1].setPrice(11.99);
        System.out.println("Initialization complete. Price of 'The Great Gatsby' updated to $11.99.");
        System.out.println("----------------------------------------------------------------------\n");


        try (Scanner scanner = new Scanner(System.in)) {

            // List titles by Author
            System.out.print("Enter Author Name to search (e.g., Joshua Bloch): ");
            String authorSearch = scanner.nextLine().trim();
            listTitlesByAuthor(library, authorSearch);

            // List titles by Category
            System.out.print("\nEnter Category to search (e.g., Fiction): ");
            String categorySearch = scanner.nextLine().trim();
            listTitlesByCategory(library, categorySearch);

            // List titles by Max Price
            System.out.print("\nEnter Maximum Price to search (e.g., 20.00): $");
            double priceSearch = scanner.nextDouble();
            listTitlesByMaxPrice(library, priceSearch);

        } catch (java.util.InputMismatchException e) {
            System.err.println("Input Error: Please ensure you enter a valid number for the price.");
        } catch (Exception e) {
            System.err.println("An unexpected error occurred: " + e.getMessage());
        }
    }

    //  Implementation of Search Methods

    // c. List titles of all books written by that particular author.
    private static void listTitlesByAuthor(Book[] library, String authorName) {
        System.out.println("\n--- Books by " + authorName + " ---");
        boolean found = false;
        for (Book book : library) {
            // Crucial: Check for null to avoid NullPointerException
            if (book != null && book.getAuthorName().equalsIgnoreCase(authorName)) {
                System.out.println("  - " + book.getBookTitle());
                found = true;
            }
        }
        if (!found) {
            System.out.println("  - No books found for this author.");
        }
    }


    private static void listTitlesByCategory(Book[] library, String category) {
        System.out.println("\n--- Books in Category: " + category + " ---");
        boolean found = false;
        for (Book book : library) {
            if (book != null && book.getCategory().equalsIgnoreCase(category)) {
                System.out.println("  - " + book.getBookTitle());
                found = true;
            }
        }
        if (!found) {
            System.out.println("  - No books found in this category.");
        }
    }


    private static void listTitlesByMaxPrice(Book[] library, double maxPrice) {
        System.out.println("\n--- Books priced <= $" + String.format("%.2f", maxPrice) + " ---");
        boolean found = false;
        for (Book book : library) {
            // Comparison of primitive types (double)
            if (book != null && book.getPrice() <= maxPrice) {
                System.out.println("  - " + book.getBookTitle() + " ($" + String.format("%.2f", book.getPrice()) + ")");
                found = true;
            }
        }
        if (!found) {
            System.out.println("  - No books found within this price range.");
        }
    }
}
