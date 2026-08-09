package kfa.exception;

/**
 * Checked exception thrown when a user returns an item after the due date.
 * Carries the number of days overdue.
 */
public class ItemOverdueException extends Exception {
    private final int daysOverdue;

    public ItemOverdueException(String message, int daysOverdue) {
        super(message);
        this.daysOverdue = daysOverdue;
    }

    public int getDaysOverdue() {
        return daysOverdue;
    }
}
