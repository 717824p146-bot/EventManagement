package com.event.model;

import java.sql.Date;

public class Event {

    private int id;
    private String name;
    private Date date;
    private String venue;
    private String organizer;

    public Event() {}

    public Event(String name, Date date, String venue, String organizer) {
        this.name = name;
        this.date = date;
        this.venue = venue;
        this.organizer = organizer;
    }

    public Event(int id, String name, Date date, String venue, String organizer) {
        this.id = id;
        this.name = name;
        this.date = date;
        this.venue = venue;
        this.organizer = organizer;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }

    public String getVenue() { return venue; }
    public void setVenue(String venue) { this.venue = venue; }

    public String getOrganizer() { return organizer; }
    public void setOrganizer(String organizer) { this.organizer = organizer; }
}