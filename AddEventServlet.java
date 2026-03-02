package com.event.servlet;

import java.io.IOException;
import java.sql.Date;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.event.dao.*;
import com.event.model.Event;

@WebServlet("/addEvent")
public class AddEventServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String name = request.getParameter("name");
        Date date = Date.valueOf(request.getParameter("date"));
        String venue = request.getParameter("venue");
        String organizer = request.getParameter("organizer");

        Event event = new Event(name, date, venue, organizer);
        EventDAO dao = new EventDAOImpl();

        dao.addEvent(event);
        response.sendRedirect("viewEvent");
    }
}