package kfa.exception;

/**
 * Checked exception thrown when a user tries to borrow an item that is currently unavailable.
 */
public class BookNotAvailableException extends Exception {
    public BookNotAvailableException(String message) {
        super(message);
    }
}
