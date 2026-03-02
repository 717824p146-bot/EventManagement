package com.event.dao;

import java.util.List;
import com.event.model.Event;

public interface EventDAO {

    boolean addEvent(Event event);
    List<Event> getAllEvents();
    Event getEventById(int id);
    boolean updateEvent(Event event);
    boolean deleteEvent(int id);
}