package controller;

import model.Flight;
import service.ChangesDB;
import service.FlightDB;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.Instant;

@WebServlet("/UpdateFlightGate")
public class UpdateFlightGateServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        final int flightId;
        try {
            flightId = Integer.parseInt(request.getParameter("flightId"));
        } catch (NumberFormatException exception) {
            request.setAttribute("error", "Flight not found");
            request.getRequestDispatcher("addUpdateFlight.jsp").forward(request, response);
            return;
        }

        String gate = request.getParameter("gate");
        FlightDB flights = new FlightDB();
        Flight flight = flights.getFlightById(flightId);
        if (flight == null) {
            request.setAttribute("error", "Flight not found");
            request.getRequestDispatcher("addUpdateFlight.jsp").forward(request, response);
            return;
        }
        if (gate == null || gate.trim().isEmpty()) {
            request.setAttribute("error", "Gate is required.");
            request.getRequestDispatcher("EditFlight?flightId=" + flightId).forward(request, response);
            return;
        }
        if (!flights.updateFlightGate(flightId, gate)) {
            request.setAttribute("error", "Gate is already assigned to a flight at this time.");
            request.getRequestDispatcher("EditFlight?flightId=" + flightId).forward(request, response);
            return;
        }

        new ChangesDB().insertChange(flightId, "Gate changed from " + flight.getGate()
                + " to " + gate.trim() + " at " + Instant.now());
        response.sendRedirect("addUpdateFlight.jsp");
    }
}
