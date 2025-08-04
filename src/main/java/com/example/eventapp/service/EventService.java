package com.example.eventapp.service;

import com.example.eventapp.dto.EventDto;
import com.example.eventapp.entity.Event;
import com.example.eventapp.entity.User;
import com.example.eventapp.repository.EventRepository;
import com.example.eventapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.security.Principal;
import java.util.List;
import java.util.Optional;

import org.springframework.cache.annotation.Cacheable;


@Service
public class EventService {

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private UserRepository userRepository;

    // Create Event
    public Event createEvent(EventDto dto, Principal principal) {
        User owner = userRepository.findByUsername(principal.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Event event = Event.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .eventDate(dto.getEventDate())
                .location(dto.getLocation())
                .owner(owner)
                .build();

        return eventRepository.save(event);
    }

    // Update Event
    public Event updateEvent(Long id, EventDto dto, Principal principal) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found"));

        if (!event.getOwner().getUsername().equals(principal.getName())) {
            throw new RuntimeException("Unauthorized");
        }

        event.setName(dto.getName());
        event.setDescription(dto.getDescription());
        event.setEventDate(dto.getEventDate());
        event.setLocation(dto.getLocation());

        return eventRepository.save(event);
    }

    // Delete Event
    public void deleteEvent(Long id, Principal principal) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found"));

        if (!event.getOwner().getUsername().equals(principal.getName())) {
            throw new RuntimeException("Unauthorized");
        }

        eventRepository.delete(event);
    }

    // Get all events
    @Cacheable("events")
    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    // Get event by ID
    public Optional<Event> getEventById(Long id) {
        return eventRepository.findById(id);
    }
}
