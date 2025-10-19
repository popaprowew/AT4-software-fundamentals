/**
Poorna Pramode Meepage - s4149120
 */
package flight;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Arrays;
import java.util.List;

/**
 * Manages flight search validation for the WorldWanderer system.
 * Validates input parameters against 11 conditions and stores valid inputs in instance attributes.
 */
public class FlightSearch {
    private String departureDate;
    private String departureAirportCode;
    private boolean emergencyRowSeating;
    private String returnDate;
    private String destinationAirportCode;
    private String seatingClass;
    private int adultPassengerCount;
    private int childPassengerCount;
    private int infantPassengerCount;

    // Reference date for testing (17/10/2025 as per test requirements)
    private static final LocalDate REFERENCE_DATE = LocalDate.of(2025, 10, 17);

    /**
     * Validates flight search parameters and stores them if all conditions pass.
     * Conditions include passenger counts, seating restrictions, date validity, and airport codes.
     * Returns true if valid, false otherwise, setting attributes only on success.
     *
     * @param departureDate        Departure date in dd/MM/yyyy format
     * @param departureAirportCode Three-letter departure airport code
     * @param emergencyRowSeating  True if emergency row seating is requested
     * @param returnDate           Return date in dd/MM/yyyy format
     * @param destinationAirportCode Three-letter destination airport code
     * @param seatingClass         Seating class (economy, premium economy, business, first)
     * @param adultPassengerCount  Number of adult passengers
     * @param childPassengerCount  Number of child passengers
     * @param infantPassengerCount Number of infant passengers
     * @return true if all validations pass, false otherwise
     */
    public boolean runFlightSearch(String departureDate, String departureAirportCode, boolean emergencyRowSeating,
                                  String returnDate, String destinationAirportCode, String seatingClass,
                                  int adultPassengerCount, int childPassengerCount, int infantPassengerCount) {
        // Validate dates (Condition 7: valid format, Condition 6: not past, Condition 8: return after departure)
        LocalDate depDate = parseDate(departureDate);
        LocalDate retDate = parseDate(returnDate);
        if (depDate == null || retDate == null) {
            return false; // Invalid date format
        }
        if (depDate.isBefore(REFERENCE_DATE)) {
            return false; // Departure date in the past
        }
        if (!retDate.isAfter(depDate)) {
            return false; // Return date not after departure
        }

        // Validate passenger counts (Condition 1: 1-9 total, Condition 4: max 2 children/adult, Condition 5: max 1 infant/adult)
        int totalPassengers = adultPassengerCount + childPassengerCount + infantPassengerCount;
        if (totalPassengers < 1 || totalPassengers > 9) {
            return false; // Total passengers out of range
        }
        if (childPassengerCount > 2 * adultPassengerCount) {
            return false; // Too many children per adult
        }
        if (infantPassengerCount > adultPassengerCount) {
            return false; // Too many infants per adult
        }

        // Validate seating class (Condition 9: must be valid)
        List<String> validClasses = Arrays.asList("economy", "premium economy", "business", "first");
        if (!validClasses.contains(seatingClass.toLowerCase())) {
            return false; // Invalid seating class
        }

        // Validate seating restrictions (Condition 2: no children in emergency row or first, Condition 3: no infants in emergency row or business)
        if (childPassengerCount > 0 && (emergencyRowSeating || "first".equalsIgnoreCase(seatingClass))) {
            return false; // Children in restricted seating
        }
        if (infantPassengerCount > 0 && (emergencyRowSeating || "business".equalsIgnoreCase(seatingClass))) {
            return false; // Infants in restricted seating
        }
        // Validate emergency row (Condition 10: emergency row only in economy)
        if (emergencyRowSeating && !"economy".equalsIgnoreCase(seatingClass)) {
            return false; // Emergency row in non-economy class
        }

        // Validate airport codes (Condition 11: must be valid and distinct)
        List<String> validAirports = Arrays.asList("syd", "mel", "lax", "cdg", "del", "pvg", "doh");
        if (!validAirports.contains(departureAirportCode.toLowerCase()) ||
            !validAirports.contains(destinationAirportCode.toLowerCase()) ||
            departureAirportCode.equalsIgnoreCase(destinationAirportCode)) {
            return false; // Invalid or same airport codes
        }

        // Store values if all validations pass
        this.departureDate = departureDate;
        this.departureAirportCode = departureAirportCode;
        this.emergencyRowSeating = emergencyRowSeating;
        this.returnDate = returnDate;
        this.destinationAirportCode = destinationAirportCode;
        this.seatingClass = seatingClass;
        this.adultPassengerCount = adultPassengerCount;
        this.childPassengerCount = childPassengerCount;
        this.infantPassengerCount = infantPassengerCount;

        return true;
    }

    /**
     * Parses a date string in dd/MM/yyyy format with strict validation.
     * Returns null if the date is invalid, empty, or null.
     *
     * @param dateStr The date string to parse
     * @return LocalDate object or null if invalid
     */
    private LocalDate parseDate(String dateStr) {
        if (dateStr == null || dateStr.trim().isEmpty()) {
            return null;
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/uuuu")
                .withResolverStyle(ResolverStyle.STRICT);
        try {
            return LocalDate.parse(dateStr.trim(), formatter);
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    // Getters for attribute validation in tests
    public String getDepartureDate() { return departureDate; }
    public String getDepartureAirportCode() { return departureAirportCode; }
    public boolean getEmergencyRowSeating() { return emergencyRowSeating; }
    public String getReturnDate() { return returnDate; }
    public String getDestinationAirportCode() { return destinationAirportCode; }
    public String getSeatingClass() { return seatingClass; }
    public int getAdultPassengerCount() { return adultPassengerCount; }
    public int getChildPassengerCount() { return childPassengerCount; }
    public int getInfantPassengerCount() { return infantPassengerCount; }
}