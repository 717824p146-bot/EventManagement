package com.event.dao;

import java.sql.*;
import java.util.*;
import com.event.model.Event;
import com.event.util.DBConnection;

public class EventDAOImpl implements EventDAO {

    public boolean addEvent(Event event) {
        try (Connection con = DBConnection.getConnection()) {

            String sql = "INSERT INTO event(name,date,venue,organizer) VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, event.getName());
            ps.setDate(2, event.getDate());
            ps.setString(3, event.getVenue());
            ps.setString(4, event.getOrganizer());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<Event> getAllEvents() {
        List<Event> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection()) {

            String sql = "SELECT * FROM event";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Event event = new Event(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDate("date"),
                        rs.getString("venue"),
                        rs.getString("organizer")
                );
                list.add(event);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public Event getEventById(int id) {
        try (Connection con = DBConnection.getConnection()) {

            String sql = "SELECT * FROM event WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Event(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDate("date"),
                        rs.getString("venue"),
                        rs.getString("organizer")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public boolean updateEvent(Event event) {
        try (Connection con = DBConnection.getConnection()) {

            String sql = "UPDATE event SET name=?,date=?,venue=?,organizer=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, event.getName());
            ps.setDate(2, event.getDate());
            ps.setString(3, event.getVenue());
            ps.setString(4, event.getOrganizer());
            ps.setInt(5, event.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean deleteEvent(int id) {
        try (Connection con = DBConnection.getConnection()) {

            String sql = "DELETE FROM event WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}