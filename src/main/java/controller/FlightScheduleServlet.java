package controller;

import model.Flight;
import service.FlightDB;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/FlightSchedule")
public class FlightScheduleServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Flight> flights = new FlightDB().getAllFlights();
        request.setAttribute("flights", flights);
        request.getRequestDispatcher("flightSchedule.jsp").forward(request, response);
    }
}
