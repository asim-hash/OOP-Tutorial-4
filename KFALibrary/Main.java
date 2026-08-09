import kfa.model.Book;
import kfa.model.DVD;
import kfa.model.LibraryItem;
import kfa.model.Magazine;
import kfa.model.Renewable;
import kfa.exception.BookNotAvailableException;
import kfa.exception.ItemOverdueException;
import kfa.service.LibrarySystem;

/**
 * Main driver class that demonstrates the progressive development of the KFALibrary system.
 * Sections A‑D are exercised in separate static methods so you can see the output of each stage.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("=== Section A: Java & OOP Foundations ===");
        testSectionA();

        System.out.println("\n=== Section B: Inheritance & Interfaces ===");
        testSectionB();

        System.out.println("\n=== Section C: Exception Handling & Packages ===");
        testSectionC();

        System.out.println("\n=== Section D: Strings ===");
        testSectionD();
    }

    /* ---------- Section A ---------- */
    private static void testSectionA() {
        // A1: Book blueprint
        Book b1 = new Book("Clean Code", "Robert Martin", "9780132350884", 850.0);
        Book b2 = new Book("Effective Java", "Joshua Bloch", "9780134685991", 950.0);
        Book b3 = new Book("Design Patterns", "Erich Gamma", "9780201633610", 780.0);
        Book b4 = new Book("Refactoring", "Martin Fowler", "9780201485677", 820.0);

        Book[] books = {b1, b2, b3, b4};
        for (Book book : books) {
            System.out.println(book);
        }
        System.out.println("Total books created: " + Book.getTotalBooks());
    }

    /* ---------- Section B ---------- */
    private static void testSectionB() {
        LibraryItem[] items = new LibraryItem[4];
        items[0] = new Book("Clean Code", "Robert Martin", "9780132350884", 850.0);
        items[1] = new Magazine("Java Magazine", "Jan 2024", "9780000000011", 120.0, 24);
        items[2] = new DVD("Inception", "Christopher Nolan", "9780000000022", 250.0, 148);
        items[3] = new Book("Effective Java", "Joshua Bloch", "9780134685991", 950.0);

        for (LibraryItem item : items) {
            System.out.println(item);
            System.out.println("  Lending period: " + item.getLendingPeriodDays() + " days");
            // Polymorphic call to renew if the item implements Renewable
            if (item instanceof Renewable r) {
                r.renew(7); // try to renew for an extra week
                System.out.println("  Renewed (extra 7 days). New lending period: " + item.getLendingPeriodDays() + " days");
            }
            System.out.println();
        }
    }

    /* ---------- Section C ---------- */
    private static void testSectionC() {
        LibrarySystem lib = new LibrarySystem();

        Book book = new Book("Clean Code", "Robert Martin", "9780132350884", 850.0);
        Magazine mag = new Magazine("Java Magazine", "Jan 2024", "9780000000011", 120.0, 24);
        DVD dvd = new DVD("Inception", "Christopher Nolan", "9780000000022", 250.0, 148);

        // Successful borrow
        try {
            lib.borrowItem(book);
            System.out.println("Borrowed: " + book.getTitle());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Transaction processed for: " + book.getTitle());
        }

        // Try to borrow same book again -> BookNotAvailableException
        try {
            lib.borrowItem(book);
        } catch (BookNotAvailableException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Transaction processed for: " + book.getTitle());
        }

        // Return the book (on time)
        try {
            lib.returnItem(book, 0);
            System.out.println("Returned (on time): " + book.getTitle());
        } catch (ItemOverdueException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Transaction processed for: " + book.getTitle());
        }

        // Return the book late (3 days) -> ItemOverdueException
        try {
            lib.returnItem(book, 3);
        } catch (ItemOverdueException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Transaction processed for: " + book.getTitle());
        }

        // Test Magazine and DVD borrow/return (should work)
        try {
            lib.borrowItem(mag);
            System.out.println("Borrowed Magazine: " + mag.getTitle());
            lib.returnItem(mag, 0);
            System.out.println("Returned Magazine: " + mag.getTitle());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            lib.borrowItem(dvd);
            System.out.println("Borrowed DVD: " + dvd.getTitle());
            lib.returnItem(dvd, 0);
            System.out.println("Returned DVD: " + dvd.getTitle());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /* ---------- Section D ---------- */
    private static void testSectionD() {
        // D1: Member ID generator
        System.out.println("Member ID for \"Aarav Shrestha\": " + LibrarySystem.generateMemberId("Aarav Shrestha"));
        System.out.println("Member ID for \"John\": " + LibrarySystem.generateMemberId("John")); // single-word name
        System.out.println("Member ID for \"  alice   cooper  \": " + LibrarySystem.generateMemberId("  alice   cooper  "));

        // D2: ISBN sanity check
        String[] testIsbns = {
                "9780132350884", // valid
                "0780132350884", // starts with 0 -> invalid
                "978013235088",  // length 12 -> invalid
                "97801323508a4", // contains non-digit -> invalid
                "97801323508845" // length 14 -> invalid
        };
        for (String isbn : testIsbns) {
            System.out.println("ISBN \"" + isbn + "\" valid? " + LibrarySystem.isValidIsbn(isbn));
        }

        // D3: Catalogue report with StringBuilder
        LibraryItem[] catalogue = {
                new Book("Clean Code", "Robert Martin", "9780132350884", 850.0),
                new Magazine("Java Magazine", "Jan 2024", "9780000000011", 120.0, 24),
                new DVD("Inception", "Christopher Nolan", "9780000000022", 250.0, 148),
                new Book("Effective Java", "Joshua Bloch", "9780134685991", 950.0)
        };
        // Simulate some borrowings to show availability changes
        LibrarySystem lib = new LibrarySystem();
        try { lib.borrowItem(catalogue[0]); } catch (Exception ignored) {}
        try { lib.borrowItem(catalogue[2]); } catch (Exception ignored) {}

        String report = LibrarySystem.buildCatalogueReport(catalogue, "java");
        System.out.println("\nCatalogue Report (filtered by 'java'):");
        System.out.println(report);
    }
}
