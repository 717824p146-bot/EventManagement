<%@ page import="java.util.*,com.event.model.Event" %>

<h2>All Events</h2>

<table border="1">
<tr>
<th>ID</th><th>Name</th><th>Date</th><th>Venue</th><th>Organizer</th><th>Action</th>
</tr>

<%
List<Event> list = (List<Event>) request.getAttribute("events");
for(Event e : list){
%>
<tr>
<td><%= e.getId() %></td>
<td><%= e.getName() %></td>
<td><%= e.getDate() %></td>
<td><%= e.getVenue() %></td>
<td><%= e.getOrganizer() %></td>
<td>
<a href="updateEvent?id=<%=e.getId()%>">Edit</a> |
<a href="deleteEvent?id=<%=e.getId()%>">Delete</a>
</td>
</tr>
<% } %>
</table>

<br><a href="view/add_event.jsp">Add New Event</a>