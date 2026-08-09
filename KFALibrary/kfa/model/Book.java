package kfa.model;

/**
 * Concrete library item representing a book.
 * Extends LibraryItem and implements Renewable (books can be renewed).
 */
public class Book extends LibraryItem implements Renewable {
    // static field to count how many Book objects have been created
    private static int totalBooks = 0;

    public Book(String title, String author, String isbn, double price) {
        super(title, author, isbn, price);
        totalBooks++; // increment static counter
    }

    @Override
    public int getLendingPeriodDays() {
        return 14; // books lend for 14 days
    }

    @Override
    public void renew(int extraDays) {
        // For simplicity we just add the extra days to the lending period.
        // In a real system you would adjust a due‑date field.
        System.out.println("Renewing book by " + extraDays + " day(s).");
        // No state change needed for the demo; the method fulfills the interface.
    }

    public static int getTotalBooks() {
        return totalBooks;
    }

    // Override toString to include the static counter if desired (optional)
    @Override
    public String toString() {
        String base = super.toString();
        // Show total books created so far (just for demonstration)
        return base + " [Total Books: " + totalBooks + "]";
    }
}
