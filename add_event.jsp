<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h2>Add Event</h2>

<form action="../addEvent" method="post">
    Name: <input type="text" name="name" required><br><br>
    Date: <input type="date" name="date" required><br><br>
    Venue: <input type="text" name="venue" required><br><br>
    Organizer: <input type="text" name="organizer" required><br><br>
    <input type="submit" value="Add Event">
</form>
</body>
</html>