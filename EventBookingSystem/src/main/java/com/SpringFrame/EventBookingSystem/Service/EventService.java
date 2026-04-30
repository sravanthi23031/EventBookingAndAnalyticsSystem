package com.SpringFrame.EventBookingSystem.Service;

import com.SpringFrame.EventBookingSystem.model.Event;
import java.util.List;

public interface EventService {

    List<Event> getAllEvents();

    Event getEventById(Long id);

    Event saveEvent(Event event);

    void deleteEvent(Long id);

    List<String> getSoldOutEvents();
}