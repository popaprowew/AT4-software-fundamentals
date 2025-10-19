/**
Poorna Pramode Meepage - s4149120
 */
package flight;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FlightSearchTest {
    private FlightSearch flightSearch;

    /**
     * Initializes a new FlightSearch instance before each test to ensure a clean state.
     */
    @BeforeEach
    void setUp() {
        flightSearch = new FlightSearch();
    }

    /**
     * Tests valid input combinations to ensure runFlightSearch returns true and
     * attributes are correctly set. Covers four valid test cases with varied airports
     * and seating classes, testing case-insensitive inputs.
     */
    
    /**
     * Tests Condition 1: Total passengers must be between 1 and 9.
     * Verifies false return and unset attributes for 0 and 10 passengers.
     */
    @Test
    void testCondition1_InvalidPassengerCount() {
        // Test Case 2.1: Zero passengers (below valid range)
        assertFalse(flightSearch.runFlightSearch("18/10/2025", "syd", false, "20/10/2025", "mel", "economy", 0, 0, 0));
        assertNull(flightSearch.getDepartureDate(), "Departure date should be null on failure");
        assertNull(flightSearch.getDepartureAirportCode(), "Departure airport should be null on failure");
        assertFalse(flightSearch.getEmergencyRowSeating(), "Emergency row should remain false");
        assertNull(flightSearch.getReturnDate(), "Return date should be null on failure");
        assertNull(flightSearch.getDestinationAirportCode(), "Destination airport should be null on failure");
        assertNull(flightSearch.getSeatingClass(), "Seating class should be null on failure");
        assertEquals(0, flightSearch.getAdultPassengerCount(), "Adult count should remain 0");
        assertEquals(0, flightSearch.getChildPassengerCount(), "Child count should remain 0");
        assertEquals(0, flightSearch.getInfantPassengerCount(), "Infant count should remain 0");

        // Test Case 2.2: 10 passengers (above valid range)
        assertFalse(flightSearch.runFlightSearch("18/10/2025", "syd", false, "20/10/2025", "mel", "economy", 5, 3, 2));
        assertNull(flightSearch.getDepartureDate(), "Departure date should be null on failure");
    }

    /**
     * Tests Condition 2: Children cannot be in restricted seating (emergency row or first class).
     * Verifies false return and unset attributes when children are present.
     */
    @Test
    void testCondition2_ChildrenInRestrictedSeating() {
        // Test Case 3.1: Child in emergency row
        assertFalse(flightSearch.runFlightSearch("18/10/2025", "syd", true, "20/10/2025", "mel", "economy", 1, 1, 0));
        assertNull(flightSearch.getDepartureDate(), "Departure date should be null on failure");

        // Test Case 3.2: Child in first class
        assertFalse(flightSearch.runFlightSearch("18/10/2025", "syd", false, "20/10/2025", "mel", "First", 1, 1, 0));
        assertNull(flightSearch.getDepartureDate(), "Departure date should be null on failure");
    }

    /**
     * Tests Condition 3: Infants cannot be in restricted seating (emergency row or business class).
     * Verifies false return and unset attributes when infants are present.
     */
    @Test
    void testCondition3_InfantsInRestrictedSeating() {
        // Test Case 4.1: Infant in emergency row
        assertFalse(flightSearch.runFlightSearch("18/10/2025", "syd", true, "20/10/2025", "mel", "economy", 1, 0, 1));
        assertNull(flightSearch.getDepartureDate(), "Departure date should be null on failure");

        // Test Case 4.2: Infant in business class
        assertFalse(flightSearch.runFlightSearch("18/10/2025", "syd", false, "20/10/2025", "mel", "Business", 1, 0, 1));
        assertNull(flightSearch.getDepartureDate(), "Departure date should be null on failure");
    }

    /**
     * Tests Condition 4: Max 2 children per adult.
     * Verifies false return and unset attributes for invalid ratios.
     */
    @Test
    void testCondition4_InvalidChildAdultRatio() {
        // Test Case 5.1: 3 children with 1 adult
        assertFalse(flightSearch.runFlightSearch("18/10/2025", "syd", false, "20/10/2025", "mel", "economy", 1, 3, 0));
        assertNull(flightSearch.getDepartureDate(), "Departure date should be null on failure");

        // Test Case 5.2: 1 child with 0 adults
        assertFalse(flightSearch.runFlightSearch("18/10/2025", "syd", false, "20/10/2025", "mel", "economy", 0, 1, 0));
        assertNull(flightSearch.getDepartureDate(), "Departure date should be null on failure");
    }

    /**
     * Tests Condition 5: Max 1 infant per adult.
     * Verifies false return and unset attributes for invalid ratios.
     */
    @Test
    void testCondition5_InvalidInfantAdultRatio() {
        // Test Case 6.1: 2 infants with 1 adult
        assertFalse(flightSearch.runFlightSearch("18/10/2025", "syd", false, "20/10/2025", "mel", "economy", 1, 0, 2));
        assertNull(flightSearch.getDepartureDate(), "Departure date should be null on failure");

        // Test Case 6.2: 1 infant with 0 adults
        assertFalse(flightSearch.runFlightSearch("18/10/2025", "syd", false, "20/10/2025", "mel", "economy", 0, 0, 1));
        assertNull(flightSearch.getDepartureDate(), "Departure date should be null on failure");
    }

    /**
     * Tests Condition 6: Departure date must not be in the past (relative to 17/10/2025).
     * Verifies false return and unset attributes for past dates.
     */
    @Test
    void testCondition6_PastDepartureDate() {
        // Test Case 7.1: Departure yesterday
        assertFalse(flightSearch.runFlightSearch("16/10/2025", "syd", false, "20/10/2025", "mel", "economy", 1, 0, 0));
        assertNull(flightSearch.getDepartureDate(), "Departure date should be null on failure");

        // Test Case 7.2: Departure far past
        assertFalse(flightSearch.runFlightSearch("01/01/2025", "syd", false, "20/10/2025", "mel", "economy", 1, 0, 0));
        assertNull(flightSearch.getDepartureDate(), "Departure date should be null on failure");
    }

    /**
     * Tests Condition 7: Dates must be in valid dd/MM/yyyy format.
     * Verifies false return and unset attributes for invalid formats.
     */
    @Test
    void testCondition7_InvalidDateFormats() {
        // Test Case 8.1: Invalid leap year date
        assertFalse(flightSearch.runFlightSearch("29/02/2026", "syd", false, "20/10/2025", "mel", "economy", 1, 0, 0));
        assertNull(flightSearch.getDepartureDate(), "Departure date should be null on failure");

        // Test Case 8.2: Invalid month date (April has 30 days)
        assertFalse(flightSearch.runFlightSearch("31/04/2025", "syd", false, "20/10/2025", "mel", "economy", 1, 0, 0));
        assertNull(flightSearch.getDepartureDate(), "Departure date should be null on failure");
    }

    /**
     * Tests Condition 8: Return date must be after departure date.
     * Verifies false return and unset attributes for same or earlier return dates.
     */
    @Test
    void testCondition8_ReturnBeforeDeparture() {
        // Test Case 9.1: Return before departure
        assertFalse(flightSearch.runFlightSearch("20/10/2025", "syd", false, "18/10/2025", "mel", "economy", 1, 0, 0));
        assertNull(flightSearch.getDepartureDate(), "Departure date should be null on failure");

        // Test Case 9.2: Return same as departure
        assertFalse(flightSearch.runFlightSearch("18/10/2025", "syd", false, "18/10/2025", "mel", "economy", 1, 0, 0));
        assertNull(flightSearch.getDepartureDate(), "Departure date should be null on failure");
    }

    /**
     * Tests Condition 9: Seating class must be valid (economy, premium economy, business, first).
     * Verifies false return and unset attributes for invalid classes, including empty string.
     */
    @Test
    void testCondition9_InvalidSeatingClass() {
        // Test Case 10.1: Invalid seating class "executive"
        assertFalse(flightSearch.runFlightSearch("18/10/2025", "syd", false, "20/10/2025", "mel", "executive", 1, 0, 0));
        assertNull(flightSearch.getDepartureDate(), "Departure date should be null on failure");

        // Test Case 10.2: Empty seating class
        assertFalse(flightSearch.runFlightSearch("18/10/2025", "syd", false, "20/10/2025", "mel", "", 1, 0, 0));
        assertNull(flightSearch.getDepartureDate(), "Departure date should be null on failure");
    }

    /**
     * Tests Condition 10: Emergency row seating only allowed in economy class.
     * Verifies false return and unset attributes for non-economy emergency rows.
     */
    @Test
    void testCondition10_EmergencyRowNonEconomy() {
        // Test Case 11.1: Emergency row in business class
        assertFalse(flightSearch.runFlightSearch("18/10/2025", "syd", true, "20/10/2025", "mel", "business", 1, 0, 0));
        assertNull(flightSearch.getDepartureDate(), "Departure date should be null on failure");

        // Test Case 11.2: Emergency row in first class
        assertFalse(flightSearch.runFlightSearch("18/10/2025", "syd", true, "20/10/2025", "mel", "first", 1, 0, 0));
        assertNull(flightSearch.getDepartureDate(), "Departure date should be null on failure");
    }

    /**
     * Tests Condition 11: Airports must be valid and distinct.
     * Verifies false return and unset attributes for invalid or same airports.
     */
    @Test
    void testCondition11_InvalidAirports() {
        // Test Case 12.1: Invalid departure airport
        assertFalse(flightSearch.runFlightSearch("18/10/2025", "xyz", false, "20/10/2025", "mel", "economy", 1, 0, 0));
        assertNull(flightSearch.getDepartureDate(), "Departure date should be null on failure");

        // Test Case 12.2: Same departure and destination airport
        assertFalse(flightSearch.runFlightSearch("18/10/2025", "syd", false, "20/10/2025", "syd", "economy", 1, 0, 0));
        assertNull(flightSearch.getDepartureDate(), "Departure date should be null on failure");
    } }