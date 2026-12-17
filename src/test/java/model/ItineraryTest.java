package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Enumeration;
import org.junit.jupiter.api.Test;

class ItineraryTest {

    @Test
    void addsAFlightAndRejectsDuplicateIds() {
        Itinerary itinerary = new Itinerary();
        Flight first = flight(101);
        Flight sameId = flight(101);

        assertTrue(itinerary.addFlight(first));
        assertFalse(itinerary.addFlight(sameId));
        assertEquals(1, itinerary.getFlights().size());
        assertTrue(itinerary.containsFlight(101));
    }

    @Test
    void rejectsNullAndDoesNotExposeMutableStorage() {
        Itinerary itinerary = new Itinerary();
        assertFalse(itinerary.addFlight(null));
        assertThrows(UnsupportedOperationException.class,
                () -> itinerary.getFlights().add(flight(102)));
        assertTrue(itinerary.getFlights().isEmpty());
    }

    @Test
    void removesAndClearsFlights() {
        Itinerary itinerary = new Itinerary();
        itinerary.addFlight(flight(101));
        itinerary.addFlight(flight(102));

        itinerary.removeFlight(101);
        assertFalse(itinerary.containsFlight(101));
        assertEquals(1, itinerary.getFlights().size());

        itinerary.clear();
        assertTrue(itinerary.getFlights().isEmpty());
    }

    @Test
    void returnsAnEnumerationSnapshot() {
        Itinerary itinerary = new Itinerary();
        itinerary.addFlight(flight(101));
        Enumeration<Flight> snapshot = itinerary.flights();
        itinerary.addFlight(flight(102));

        assertTrue(snapshot.hasMoreElements());
        assertEquals(101, snapshot.nextElement().getFlightId());
        assertFalse(snapshot.hasMoreElements());
    }

    private static Flight flight(int id) {
        Flight flight = new Flight();
        flight.setFlightId(id);
        return flight;
    }
}
