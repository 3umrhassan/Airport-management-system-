package controller;

import service.FlightDB;
import model.Itinerary;
import model.Flight;
import model.Passenger;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;

@WebServlet("/AddToItinerary")
public class AddToItineraryServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        Passenger p = session == null ? null : (Passenger) session.getAttribute("passenger");
        if (p == null) {
            res.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        String flightIdValue = req.getParameter("flightId");
        int flightId;
        try {
            flightId = Integer.parseInt(flightIdValue);
        } catch (NumberFormatException e) {
            session.setAttribute("itineraryMessage", "Choose a valid flight.");
            res.sendRedirect(req.getContextPath() + "/itinerary.jsp");
            return;
        }

        Flight f = new FlightDB().getFlightById(flightId);
        if (f == null) {
            session.setAttribute("itineraryMessage", "That flight is no longer available.");
        } else if (!p.getItinerary().addFlight(f)) {
            session.setAttribute("itineraryMessage", "That flight is already in your itinerary.");
        } else {
            session.setAttribute("itineraryMessage", "Flight added to your itinerary.");
        }

        res.sendRedirect(req.getContextPath() + "/itinerary.jsp");
    }
}
