<%@ page import="model.*, java.util.*" %>
<%@ include file="passengerNav.jsp" %>

<%
Passenger p = (Passenger) session.getAttribute("passenger");
List<Flight> flights = (p != null) ? p.getItinerary().getFlights() : new ArrayList<>();
%>

<!DOCTYPE html>
<html>
<head>
<title>My Itinerary</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.0.0/dist/css/bootstrap.min.css">
</head>

<body>

<div class="container mt-4">

<h2 class="text-center" style="color:#003366;">My Itinerary</h2>

<% String itineraryMessage = (String) session.getAttribute("itineraryMessage");
   if (itineraryMessage != null) {
       session.removeAttribute("itineraryMessage"); %>
<div class="alert alert-info" role="status"><%= itineraryMessage %></div>
<% } %>

<% if (flights.isEmpty()) { %>

<h4 class="text-center" style="color:#666;">No flights added.</h4>

<% } else { %>

<table class="table table-bordered table-striped mt-3">
    <tr style="background:#003366; color:white;">
        <th>Flight</th>
        <th>Destination</th>
        <th>Departure</th>
        <th>Terminal</th>
        <th>Remove</th>
    </tr>

<% for (Flight f : flights) { %>
<tr>
    <td><%= f.getFlightId() %></td>
    <td><%= f.getDestination() %></td>
    <td><%= f.getDepartureTime() %></td>
    <td><%= f.getTerminalId() %></td>

    <td>
        <form action="${pageContext.request.contextPath}/RemoveFromItinerary" method="post">
            <input type="hidden" name="flightId" value="<%= f.getFlightId() %>">
            <button class="btn btn-danger btn-sm">Remove</button>
        </form>
    </td>
</tr>
<% } %>

</table>

<hr>

<h4 style="color:#003366;">Choose Ticket Type</h4>
<form action="${pageContext.request.contextPath}/CheckoutItinerary" method="post">

    <select name="ticketType" class="form-control mb-3">
        <option value="economy">Economy Class</option>
        <option value="business">Business Class</option>
        <option value="student">Student Discount</option>
    </select>

    <button class="btn btn-success btn-block">Check In</button>
</form>

<% } %>

</div>

</body>
</html>
