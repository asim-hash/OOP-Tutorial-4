package kfa.model;

/**
 * Interface for items that can have their lending period extended.
 */
public interface Renewable {
    /**
     * Extends the lending period by the given number of days.
     *
     * @param extraDays number of days to add to the current lending period
     */
    void renew(int extraDays);
}
