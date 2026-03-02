package com.event.servlet;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.event.dao.*;
import com.event.model.Event;

@WebServlet("/viewEvent")
public class ViewEventServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        EventDAO dao = new EventDAOImpl();
        List<Event> list = dao.getAllEvents();

        request.setAttribute("events", list);

        try {
            request.getRequestDispatcher("view/view_events.jsp")
                   .forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}