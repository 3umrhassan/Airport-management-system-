package controller;

import model.Flight;
import model.FlightStatusLifecycle;
import service.ChangesDB;
import service.FlightDB;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.Instant;

@WebServlet("/UpdateFlight")
public class UpdateFlightServlet extends HttpServlet {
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

        String nextStatus = request.getParameter("status");
        FlightDB flights = new FlightDB();
        Flight flight = flights.getFlightById(flightId);
        if (flight == null) {
            request.setAttribute("error", "Flight not found");
            request.getRequestDispatcher("addUpdateFlight.jsp").forward(request, response);
            return;
        }

        if (!FlightStatusLifecycle.canTransition(flight.getStatus(), nextStatus)) {
            request.setAttribute("error", "Invalid flight status transition.");
            request.getRequestDispatcher("addUpdateFlight.jsp").forward(request, response);
            return;
        }

        if (!flights.updateFlightStatus(flightId, nextStatus)) {
            request.setAttribute("error", "Unable to update flight status.");
            request.getRequestDispatcher("addUpdateFlight.jsp").forward(request, response);
            return;
        }

        String message = "Flight from " + flight.getSource() + " to " + flight.getDestination()
                + " changed from " + flight.getStatus() + " to " + nextStatus
                + " at " + Instant.now();
        new ChangesDB().insertChange(flightId, message);
        response.sendRedirect("addUpdateFlight.jsp");
    }
}
