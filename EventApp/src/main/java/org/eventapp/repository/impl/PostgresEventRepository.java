package org.eventapp.repository.impl;

import org.eventapp.model.Event;
import org.eventapp.repository.EventRepository;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PostgresEventRepository implements EventRepository {

    private Connection conn;

    private void connect() {
        try {
            String URL = "jdbc:postgresql://localhost:5432/social_app";
            String USER = "postgres";
            String PASSWORD = "kokosiklove1";

            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connected to PostgreSQL database.");
        } catch (SQLException e) {
            System.out.println("Connection failed!");
            e.printStackTrace();
        }
    }

    private void closeConnection() {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
                System.out.println("Connection closed.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    @Override
    public void add(Event event) {
        connect();
        String sql = """
                INSERT INTO events (title, description, event_date, location)
                VALUES (?, ?, ?, ?)
                """;
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, event.getTitle());
            pstmt.setString(2, event.getDescription());
            pstmt.setDate(3, Date.valueOf(event.getEventDate()));
            pstmt.setString(4, event.getLocation());

            pstmt.executeUpdate();
            System.out.println("Event added: " + event.getTitle());

        } catch (SQLException e) {
            System.out.println("Failed to add event.");
            e.printStackTrace();
        } finally {
            closeConnection();
        }
    }


    @Override
    public Event getById(int id) {
        connect();
        Event event = null;
        String sql = "SELECT * FROM events WHERE id = ?";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                event = new Event();
                event.setId(rs.getInt("id"));
                event.setTitle(rs.getString("title"));
                event.setDescription(rs.getString("description"));
                event.setEventDate(rs.getDate("event_date").toLocalDate());
                event.setLocation(rs.getString("location"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeConnection();
        }
        return event;
    }


    @Override
    public List<Event> getAll() {
        connect();
        List<Event> events = new ArrayList<>();
        String sql = "SELECT * FROM events";

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Event event = new Event();
                event.setId(rs.getInt("id"));
                event.setTitle(rs.getString("title"));
                event.setDescription(rs.getString("description"));
                event.setEventDate(rs.getDate("event_date").toLocalDate());
                event.setLocation(rs.getString("location"));
                events.add(event);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeConnection();
        }
        return events;
    }

    @Override
    public void update(Event event) {
        connect();
        String sql = """
                UPDATE events
                SET title = ?, description = ?, event_date = ?, location = ?
                WHERE id = ?
                """;

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, event.getTitle());
            pstmt.setString(2, event.getDescription());
            pstmt.setDate(3, Date.valueOf(event.getEventDate()));
            pstmt.setString(4, event.getLocation());
            pstmt.setInt(5, event.getId());

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Event updated successfully.");
            } else {
                System.out.println("No event found with ID: " + event.getId());
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeConnection();
        }
    }

    @Override
    public void delete(int id) {
        connect();
        String sql = "DELETE FROM events WHERE id = ?";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Event deleted successfully.");
            } else {
                System.out.println("No event found with ID: " + id);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeConnection();
        }
    }
}
