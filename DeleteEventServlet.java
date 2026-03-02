package com.event.servlet;

import java.io.IOException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.event.dao.*;

@WebServlet("/deleteEvent")
public class DeleteEventServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        EventDAO dao = new EventDAOImpl();
        dao.deleteEvent(id);

        response.sendRedirect("viewEvent");
    }
}