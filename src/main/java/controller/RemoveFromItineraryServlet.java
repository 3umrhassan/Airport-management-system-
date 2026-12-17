package controller;

import model.Passenger;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;

@WebServlet("/RemoveFromItinerary")
public class RemoveFromItineraryServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        Passenger p = (Passenger) req.getSession().getAttribute("passenger");
        int flightId = Integer.parseInt(req.getParameter("flightId"));

        p.removeFlightFromItinerary(flightId);

        res.sendRedirect("itinerary.jsp");
    }
}
