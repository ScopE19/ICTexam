package org.eventapp.model;

import java.time.LocalDate;


public class Event {
    private int id;

    private String title;
    private String description;
    private LocalDate eventDate;
    private String location;


    public int getId() {
        return id;
    }


    public void setId(int id) {
        this.id = id;
    }



    public String getTitle() {
        return title;
    }


    public void setTitle(String title) {
        this.title = title;
    }


    public String getDescription() {
        return description;
    }


    public void setDescription(String description) {
        this.description = description;
    }


    public LocalDate getEventDate() {
        return eventDate;
    }


    public void setEventDate(LocalDate eventDate) {
        this.eventDate = eventDate;
    }


    public String getLocation() {
        return location;
    }


    public void setLocation(String location) {
        this.location = location;
    }
}