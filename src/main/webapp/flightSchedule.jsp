<%@ page import="java.util.List, model.Flight" %>
<%@ include file="passengerNav.jsp" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Flight schedule</title>
</head>
<body>
<main class="container">
    <h1>Arrivals and departures</h1>
    <%
        List<Flight> flights = (List<Flight>) request.getAttribute("flights");
        if (flights == null || flights.isEmpty()) {
    %>
        <p role="status">No flights.</p>
    <% } else { %>
        <table class="table">
            <thead><tr><th>Flight</th><th>Origin</th><th>Destination</th><th>Scheduled time</th><th>Terminal</th><th>Status</th></tr></thead>
            <tbody>
            <% for (Flight flight : flights) { %>
                <tr>
                    <td><%= flight.getFlightId() %></td>
                    <td><%= flight.getSource() %></td>
                    <td><%= flight.getDestination() %></td>
                    <td><%= flight.getDepartureTime() %></td>
                    <td><%= flight.getTerminalId() %></td>
                    <td><%= flight.getStatus() %></td>
                </tr>
            <% } %>
            </tbody>
        </table>
    <% } %>
</main>
</body>
</html>
