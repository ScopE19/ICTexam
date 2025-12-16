
package org.eventapp;

import org.eventapp.console.EventConsoleService;
import org.eventapp.repository.EventRepository;
import org.eventapp.repository.impl.MongoEventRepository;
import org.eventapp.repository.impl.PostgresEventRepository;


public class Main {

    public static void main(String[] args) {
        EventRepository repository =
//                new PostgresEventRepository();
         new MongoEventRepository();

        EventConsoleService service = new EventConsoleService(repository);
        service.run();
    }
}


