<%@ page import="model.Flight" %>
<%@ include file="adminNav.jsp" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Edit Flight</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.0.0/dist/css/bootstrap.min.css">
</head>
<body>
<%
Flight f = (Flight) request.getAttribute("flight");
%>
<div class="container text-center" style="margin-top:80px;">
    <h1 style="color:#003366; font-weight:700;">Edit Flight</h1>
    <hr style="border-top:3px solid #003366; width:60%;">
    <div class="mx-auto" style="max-width:450px; text-align:left;">
        <% if (request.getAttribute("error") != null) { %>
            <div class="alert alert-danger" role="alert"><%= request.getAttribute("error") %></div>
        <% } %>
        <form action="${pageContext.request.contextPath}/UpdateFlightGate" method="post">
            <input type="hidden" name="flightId" value="<%= f.getFlightId() %>">
            <label for="gate" style="color:#003366; font-weight:600;">Gate:</label>
            <input id="gate" name="gate" value="<%= f.getGate() == null ? "" : f.getGate() %>" class="form-control mb-3" maxlength="20" required>
            <button class="btn btn-secondary btn-block mb-4">Update Gate</button>
        </form>
        <form action="${pageContext.request.contextPath}/UpdateFlight" method="post">
            <input type="hidden" name="flightId" value="<%= f.getFlightId() %>">
            <label for="status" style="color:#003366; font-weight:600;">Status:</label>
            <select id="status" name="status" class="form-control mb-4">
                <option>Scheduled</option><option>On Time</option><option>Delayed</option><option>Boarding</option><option>Departed</option>
            </select>
            <button class="btn btn-primary btn-block" style="background:#003366; border:none;">Update Flight</button>
        </form>
    </div>
</div>
</body>
</html>
