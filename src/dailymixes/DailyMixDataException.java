package dailymixes;

/**
 * Custom exception for invalid daily mix data.
 * 
 * @author Obed Mavungu
 * @version 2026.04.07
 */
public class DailyMixDataException extends Exception {

    /**
     * Creates a new DailyMixDataException.
     * 
     * @param message
     *            exception message
     */
    public DailyMixDataException(String message) {
        super(message);
    }
}
