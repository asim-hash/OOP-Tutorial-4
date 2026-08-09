package kfa.model;

/**
 * Concrete library item representing a magazine.
 * Magazines cannot be renewed (see comment in class).
 */
public class Magazine extends LibraryItem {
    private int issueNumber; // e.g., 24 for the 24th issue

    public Magazine(String title, String author, String isbn, double price, int issueNumber) {
        super(title, author, isbn, price);
        this.issueNumber = issueNumber;
    }

    @Override
    public int getLendingPeriodDays() {
        return 7; // magazines lend for 7 days
    }

    // Magazines are NOT renewable in this library's policy.
    // Hence we deliberately do NOT implement the Renewable interface.
    // If a renewal is attempted, the caller will not find this method.

    public int getIssueNumber() {
        return issueNumber;
    }

    public void setIssueNumber(int issueNumber) {
        this.issueNumber = issueNumber;
    }

    @Override
    public String toString() {
        String base = super.toString();
        return base + " [Issue #" + issueNumber + "]";
    }
}
