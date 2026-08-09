package kfa.model;

/**
 * Concrete library item representing a DVD.
 * DVDs can be renewed (they implement Renewable).
 */
public class DVD extends LibraryItem implements Renewable {
    private int durationMinutes; // length of the film

    public DVD(String title, String author, String isbn, double price, int durationMinutes) {
        super(title, author, isbn, price);
        this.durationMinutes = durationMinutes;
    }

    @Override
    public int getLendingPeriodDays() {
        return 5; // DVDs lend for 5 days
    }

    @Override
    public void renew(int extraDays) {
        System.out.println("Renewing DVD by " + extraDays + " day(s).");
        // In a real system we would adjust the due date.
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    @Override
    public String toString() {
        String base = super.toString();
        return base + " [Duration: " + durationMinutes + " min]";
    }
}
