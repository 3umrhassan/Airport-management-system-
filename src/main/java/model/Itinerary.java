package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import java.io.Serializable;

public class Itinerary implements Serializable {

    private static final long serialVersionUID = 1L;

    private List<Flight> flights = new ArrayList<>();

    public boolean addFlight(Flight f) {
        if (f == null || containsFlight(f.getFlightId())) {
            return false;
        }
        flights.add(f);
        return true;
    }

    public void removeFlight(int flightId) {
        flights.removeIf(f -> f.getFlightId() == flightId);
    }

    public List<Flight> getFlights() {
        return Collections.unmodifiableList(flights);
    }

    // REQUIRED by Passenger.hasFlight()
    public boolean containsFlight(int flightId) {
        return flights.stream()
                      .anyMatch(f -> f.getFlightId() == flightId);
    }

    // Iterator Pattern (Enumeration)
    public Enumeration<Flight> flights() {
        return Collections.enumeration(new ArrayList<>(flights));
    }

    public void clear() {
        flights.clear();
    }

    public Itinerary copy() {
        Itinerary copy = new Itinerary();
        for (Flight flight : flights) {
            copy.addFlight(flight.copy());
        }
        return copy;
    }
}
