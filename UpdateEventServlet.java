package com.event.servlet;

import java.io.IOException;
import java.sql.Date;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.event.dao.*;
import com.event.model.Event;

@WebServlet("/updateEvent")
public class UpdateEventServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        EventDAO dao = new EventDAOImpl();
        Event event = dao.getEventById(id);

        request.setAttribute("event", event);

        try {
            request.getRequestDispatcher("view/update_event.jsp")
                   .forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        Date date = Date.valueOf(request.getParameter("date"));
        String venue = request.getParameter("venue");
        String organizer = request.getParameter("organizer");

        Event event = new Event(id, name, date, venue, organizer);
        EventDAO dao = new EventDAOImpl();
        dao.updateEvent(event);

        response.sendRedirect("viewEvent");
    }
}