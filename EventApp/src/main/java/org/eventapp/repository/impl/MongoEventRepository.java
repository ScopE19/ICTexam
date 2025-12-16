package org.eventapp.repository.impl;

import com.mongodb.client.*;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import com.mongodb.client.model.UpdateOptions;
import org.bson.Document;

import org.eventapp.model.Event;
import org.eventapp.repository.EventRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public class MongoEventRepository implements EventRepository {

    private MongoClient mongoClient;
    private MongoDatabase database;
    private MongoCollection<Document> collection;

    private void connect() {
        try {
            mongoClient = MongoClients.create("mongodb://localhost:27017");
            database = mongoClient.getDatabase("social_app");
            collection = database.getCollection("events");
            System.out.println("Connected to MongoDB");
        } catch (Exception e) {
            System.out.println("MongoDB connection failed");
            e.printStackTrace();
        }
    }

    private void close() {
        if (mongoClient != null) {
            mongoClient.close();
            System.out.println("MongoDB connection closed");
        }
    }

    @Override
    public void add(Event event) {
        connect();
        try {
            if (event.getId() == 0) {
                event.setId((int) (Math.random() * 100000));
            }

            Document doc = new Document("id", event.getId())
                    .append("title", event.getTitle())
                    .append("description", event.getDescription())
                    .append("eventDate", event.getEventDate().toString())
                    .append("location", event.getLocation());

            collection.insertOne(doc);
            System.out.println("Event inserted: " + event.getTitle());
        } finally {
            close();
        }
    }

    @Override
    public Event getById(int id) {
        connect();
        try {
            Document doc = collection.find(Filters.eq("id", id)).first();
            if (doc == null) return null;

            Event event = new Event();
            event.setId(doc.getInteger("id"));
            event.setTitle(doc.getString("title"));
            event.setDescription(doc.getString("description"));
            event.setEventDate(LocalDate.parse(doc.getString("eventDate")));
            event.setLocation(doc.getString("location"));

            return event;
        } finally {
            close();
        }
    }

    @Override
    public List<Event> getAll() {
        connect();
        List<Event> events = new ArrayList<>();
        try (MongoCursor<Document> cursor = collection.find().iterator()) {
            while (cursor.hasNext()) {
                Document doc = cursor.next();
                Event event = new Event();

                Integer id = doc.getInteger("id");
                event.setId(id != null ? id : 0);

                event.setTitle(doc.getString("title"));
                event.setDescription(doc.getString("description"));
                String dateStr = doc.getString("event_date");
                if (dateStr != null) {
                    event.setEventDate(LocalDate.parse(dateStr));
                }
                event.setLocation(doc.getString("location"));
                events.add(event);
            }
        } finally {
            close();
        }
        return events;
    }

    @Override
    public void update(Event event) {
        connect();
        try {
            collection.updateOne(
                    Filters.eq("id", event.getId()),
                    Updates.combine(
                            Updates.set("title", event.getTitle()),
                            Updates.set("description", event.getDescription()),
                            Updates.set("eventDate", event.getEventDate().toString()),
                            Updates.set("location", event.getLocation())
                    ),
                    new UpdateOptions().upsert(false)
            );
            System.out.println("Event updated: " + event.getId());
        } finally {
            close();
        }
    }

    @Override
    public void delete(int id) {
        connect();
        try {
            collection.deleteOne(Filters.eq("id", id));
            System.out.println("Event deleted: " + id);
        } finally {
            close();
        }
    }
}