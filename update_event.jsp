<%@ page import="com.event.model.Event" %>

<%
Event e = (Event) request.getAttribute("event");
%>

<h2>Update Event</h2>

<form action="updateEvent" method="post">
    <input type="hidden" name="id" value="<%=e.getId()%>">
    Name: <input type="text" name="name" value="<%=e.getName()%>"><br><br>
    Date: <input type="date" name="date" value="<%=e.getDate()%>"><br><br>
    Venue: <input type="text" name="venue" value="<%=e.getVenue()%>"><br><br>
    Organizer: <input type="text" name="organizer" value="<%=e.getOrganizer()%>"><br><br>
    <input type="submit" value="Update">
</form>