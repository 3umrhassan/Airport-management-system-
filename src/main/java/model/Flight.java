package model;

import java.io.Serializable;

public class Flight implements Serializable {

    private static final long serialVersionUID = 1L;

    private int flightId;
    private String source;
    private String destination;
    private String departureTime; // DATETIME as String
    private String status;
    private int terminalId;
    private String gate;

    public int getFlightId() { return flightId; }
    public void setFlightId(int flightId) { this.flightId = flightId; }

    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public String getDepartureTime() { return departureTime; }
    public void setDepartureTime(String departureTime) { this.departureTime = departureTime; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getGate() { return gate; }
    public void setGate(String gate) { this.gate = gate == null ? null : gate.trim(); }

    public int getTerminalId() { return terminalId; }
    public void setTerminalId(int terminalId) { this.terminalId = terminalId; }

    public Flight copy() {
        Flight copy = new Flight();
        copy.flightId = flightId;
        copy.source = source;
        copy.destination = destination;
        copy.departureTime = departureTime;
        copy.status = status;
        copy.terminalId = terminalId;
        copy.gate = gate;
        return copy;
    }
}


