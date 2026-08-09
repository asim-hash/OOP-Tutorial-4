package kfa.service;

import kfa.exception.BookNotAvailableException;
import kfa.exception.ItemOverdueException;
import kfa.model.LibraryItem;
import kfa.model.Renewable;

import java.util.Random;

/**
 * Service class that orchestrates library operations:
 * borrowing, returning, member‑ID generation, ISBN validation,
 * and catalogue reporting.
 */
public class LibrarySystem {

    /**
     * Borrow an item. Throws BookNotAvailableException if the item is already lent out.
     *
     * @param item the item to borrow
     * @throws BookNotAvailableException if item.isAvailable() == false
     */
    public void borrowItem(LibraryItem item) throws BookNotAvailableException {
        if (!item.isAvailable()) {
            throw new BookNotAvailableException(
                    "Sorry, \"" + item.getTitle() + "\" is currently unavailable."
            );
        }
        item.setAvailable(false);
    }

    /**
     * Return an item. Throws ItemOverdueException if daysLate > 0.
     *
     * @param item   the item being returned
     * @param daysLate how many days the return is late (0 = on time)
     * @throws ItemOverdueException if daysLate > 0
     */
    public void returnItem(LibraryItem item, int daysLate) throws ItemOverdueException {
        if (daysLate > 0) {
            throw new ItemOverdueException(
                    "Item \"" + item.getTitle() + "\" is returned " + daysLate + " day(s) late.",
                    daysLate
            );
        }
        item.setAvailable(true);
    }

    /**
     * Generates a member ID from a full name.
     * Format: first 3 letters of first name (uppercase) +
     *         first 2 letters of last name (uppercase) +
     *         a random 3‑digit number.
     * If the name consists of a single word, the last‑name part uses the first two
     * letters of that same word (or pads with 'X' if needed).
     *
     * @param fullName the member's full name (may contain extra spaces)
     * @return generated member ID
     */
    public static String generateMemberId(String fullName) {
        if (fullName == null) return "???";

        String trimmed = fullName.trim();
        String[] parts = trimmed.split("\\s+");
        String first = parts.length > 0 ? parts[0] : "";
        String last = parts.length > 1 ? parts[1] : "";

        // Take first 3 letters of first name (or pad with 'X')
        String firstPart = first.toUpperCase();
        if (firstPart.length() >= 3) {
            firstPart = firstPart.substring(0, 3);
        } else {
            firstPart = (firstPart + "XXX").substring(0, 3);
        }

        // Take first 2 letters of last name (handle missing last name)
        String lastPart;
        if (!last.isEmpty()) {
            lastPart = last.toUpperCase();
            if (lastPart.length() >= 2) {
                lastPart = lastPart.substring(0, 2);
            } else {
                lastPart = (lastPart + "X").substring(0, 2);
            }
        } else {
            // No last name: use first two letters of first name (or 'XX')
            lastPart = (first.length() >= 2 ? first.substring(0, 2) : (first + "XX")).toUpperCase();
            if (lastPart.length() > 2) lastPart = lastPart.substring(0, 2);
        }

        // Random 3‑digit number
        Random rand = new Random();
        int randNum = 100 + rand.nextInt(900); // 100‑999 inclusive
        return firstPart + lastPart + randNum;
    }

    /**
     * Validates an ISBN‑13 string.
     * Returns true only if:
     *   - length is exactly 13
     *   - all characters are digits
     *   - first digit is not '0'
     *
     * @param isbn the ISBN string to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidIsbn(String isbn) {
        if (isbn == null || isbn.length() != 13) return false;
        if (isbn.charAt(0) == '0') return false;
        for (int i = 0; i < isbn.length(); i++) {
            char c = isbn.charAt(i);
            if (!Character.isDigit(c)) return false;
        }
        return true;
    }

    /**
     * Builds a multi‑line catalogue report using StringBuilder.
     * Optionally filters titles that contain a keyword (case‑insensitive).
     *
     * @param items   array of LibraryItem objects to report on
     * @param keyword if non‑empty, only items whose title contains this word are included
     * @return formatted report string
     */
    public static String buildCatalogueReport(LibraryItem[] items, String keyword) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== Library Catalogue ===\n");
        boolean anyMatch = false;

        for (LibraryItem item : items) {
            String title = item.getTitle();
            boolean matches = keyword == null || keyword.isBlank()
                    || title.toLowerCase().contains(keyword.toLowerCase().trim());

            if (matches) {
                anyMatch = true;
                sb.append("- ")
                  .append(title)
                  .append(" (")
                  .append(item.isAvailable() ? "Available" : "On Loan")
                  .append(")\n");
            }
        }

        if (!anyMatch) {
            sb.append("(No items match the given keyword.)\n");
        }
        sb.append("==========================");
        return sb.toString();
    }

    // Overload for convenience when no filtering is needed
    public static String buildCatalogueReport(LibraryItem[] items) {
        return buildCatalogueReport(items, "");
    }
}
