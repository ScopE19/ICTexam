package org.eventapp.repository;

import org.eventapp.model.Event;
import java.util.List;


public interface EventRepository {
    void add(Event event);
    Event getById(int id);
    List<Event> getAll();
    void update(Event event);
    void delete(int id);
}