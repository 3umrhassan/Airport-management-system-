package controller;

import model.*;
import service.AirportFacade;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;

@WebServlet("/CheckoutItinerary")
public class CheckoutItineraryServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        Passenger p = (Passenger) req.getSession().getAttribute("passenger");
        if (p == null) {
            res.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        if (p.getItinerary().getFlights().isEmpty()) {
            req.getSession().setAttribute("itineraryMessage", "Add at least one flight before check-in.");
            res.sendRedirect(req.getContextPath() + "/itinerary.jsp");
            return;
        }

        String type = req.getParameter("ticketType");

        CheckInStrategy strategy = null;

        if (type != null) {
            switch (type) {
                case "economy":  strategy = new EconomyPrice(); break;
                case "business": strategy = new BusinessPrice(); break;
                case "student":  strategy = new StudentPrice(); break;
                default: break;
            }
        }

        if (strategy == null) {
            req.getSession().setAttribute("itineraryMessage", "Choose a valid ticket type.");
            res.sendRedirect(req.getContextPath() + "/itinerary.jsp");
            return;
        }

        AirportFacade facade = new AirportFacade(strategy);
        facade.checkIn(p, p.getItinerary());

        p.getItinerary().clear();

        res.sendRedirect("boarding.jsp");
    }
}
