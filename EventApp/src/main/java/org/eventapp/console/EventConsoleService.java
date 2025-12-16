package org.eventapp.console;

import org.eventapp.model.Event;
import org.eventapp.repository.EventRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class EventConsoleService {

    private final EventRepository repository;
    private final Scanner input = new Scanner(System.in);

    public EventConsoleService(EventRepository repository) {
        this.repository = repository;
    }

    public void run() {
        int choice;

        System.out.println("=== Event Management System ===");

        do {
            printMenu();
            choice = input.nextInt();
            input.nextLine(); // clear buffer

            switch (choice) {
                case 1 -> addEvent();
                case 2 -> listEvents();
                case 3 -> updateEvent();
                case 4 -> deleteEvent();
                case 5 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice");
            }

        } while (choice != 5);
    }

    private void printMenu() {
        System.out.println("""
                
                1 - Add Event
                2 - List Events
                3 - Update Event
                4 - Delete Event
                5 - Exit
                Choose option:
                """);
    }

    private void addEvent() {
        Event event = new Event();

        System.out.print("Title: ");
        event.setTitle(input.nextLine());

        System.out.print("Description: ");
        event.setDescription(input.nextLine());

        System.out.print("Date (YYYY-MM-DD): ");
        event.setEventDate(LocalDate.parse(input.nextLine()));

        System.out.print("Location: ");
        event.setLocation(input.nextLine());

        repository.add(event);
        System.out.println("Event added.");
    }

    private void listEvents() {
        List<Event> events = repository.getAll();
        if (events.isEmpty()) {
            System.out.println("No events found.");
            return;
        }

        events.forEach(e ->
                System.out.println(e.getId() + " | " + e.getTitle() + " | " + e.getLocation())
        );
    }

    private void updateEvent() {
        System.out.print("Enter event id: ");
        int id = input.nextInt();
        input.nextLine();

        Event event = repository.getById(id);
        if (event == null) {
            System.out.println("Event not found.");
            return;
        }

        System.out.print("New title: ");
        event.setTitle(input.nextLine());

        System.out.print("New location: ");
        event.setLocation(input.nextLine());

        repository.update(event);
        System.out.println("Event updated.");
    }

    private void deleteEvent() {
        System.out.print("Enter event id: ");
        int id = input.nextInt();

        repository.delete(id);
        System.out.println("Event deleted (if existed).");
    }
}


