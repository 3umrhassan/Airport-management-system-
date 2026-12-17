package model;

import java.util.HashMap;

public class TerminalRegistry {

    private static HashMap<Integer, Terminal> terminals = new HashMap<>();

    // Register terminal in memory
    public static void registerTerminal(Terminal t) {
        terminals.put(t.getTerminalId(), t);
        System.out.println("[Registry] Registered terminal: " + t.getName());
    }

    // Get terminal by ID
    public static Terminal getTerminalById(int id) {
        return terminals.get(id);
    }

    // Get terminal by type
    public static Terminal getTerminalByType(String type) {

        type = type.toLowerCase();

        for (Terminal t : terminals.values()) {
            if (t.getName().toLowerCase().equals(type)) {
                return t;
            }
        }
        return null;
    }

    public static boolean isLoaded() {
        return !terminals.isEmpty();
    }
}
