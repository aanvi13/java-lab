public class Book {
    // Private fields (Encapsulation)
    private String bookTitle;
    private String authorName;
    private String isbn;
    private double price;
    private String category;

    // Default Constructor (Line 9 in your screenshot)
    public Book() {
        // No explicit initialization needed, fields default to null/0.0
    }

    // Full Constructor (Starting around Line 15 in your screenshot)
    public Book(String bookTitle, String authorName, String isbn, double price, String category) {
        this.bookTitle = bookTitle;
        this.authorName = authorName;
        this.isbn = isbn;
        this.price = price;
        this.category = category;
    }

    // --- Getters ---
    public String getBookTitle() {
        return bookTitle;
    }

    public String getAuthorName() {
        return authorName;
    }

    public String getIsbn() {
        return isbn;
    }

    public double getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }

    // --- Setters (Required by assignment) ---
    public void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // Optional but useful toString method
    @Override
    public String toString() {
        return "Title: " + bookTitle +
                " | Author: " + authorName +
                " | Price: $" + String.format("%.2f", price) +
                " | Category: " + category;
    }
}