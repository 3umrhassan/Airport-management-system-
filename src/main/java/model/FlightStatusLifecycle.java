package model;

import java.util.Map;
import java.util.Set;

/** Defines the supported forward-only flight status lifecycle. */
public final class FlightStatusLifecycle {
    private static final Map<String, Set<String>> NEXT_STATUSES = Map.of(
            "Scheduled", Set.of("On Time"),
            "On Time", Set.of("Delayed"),
            "Delayed", Set.of("Boarding"),
            "Boarding", Set.of("Departed"),
            "Departed", Set.of());

    private FlightStatusLifecycle() { }

    public static boolean canTransition(String current, String next) {
        if (current == null || next == null) {
            return false;
        }
        Set<String> allowed = NEXT_STATUSES.get(current.trim());
        return allowed != null && allowed.contains(next.trim());
    }
}
