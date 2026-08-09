package kfa.model;

/**
 * Abstract base class for all items that can be lent from the library.
 * Holds the common state and declares the lending‑period contract.
 */
public abstract class LibraryItem {
    private String title;
    private String author; // kept for compatibility with Book; subclasses may ignore if not relevant
    private String isbn;
    private double price;
    private boolean available; // true = on shelf, false = currently lent out

    public LibraryItem(String title, String author, String isbn, double price) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.price = price;
        this.available = true; // newly created items are available
    }

    // Getters & Setters (price validation is done in subclasses if needed)
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public double getPrice() { return price; }
    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        this.price = price;
    }

    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    /**
     * Subclasses must implement this to return the lending period (in days) for that item type.
     */
    public abstract int getLendingPeriodDays();

    @Override
    public String toString() {
        String avail = available ? "(Available)" : "(On Loan)";
        return String.format("[%s] %s by %s — Rs %.2f %s", isbn, title, author, price, avail);
    }
}
