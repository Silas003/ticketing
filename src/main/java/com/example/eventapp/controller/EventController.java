package com.example.eventapp.controller;

import com.example.eventapp.dto.EventDto;
import com.example.eventapp.entity.Event;
import com.example.eventapp.service.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.security.Principal;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@RestController
@RequestMapping("/events")
@RequiredArgsConstructor
public class EventController {

    private final EventService eventService;

    // SSE emitters list
    private final List<SseEmitter> emitters = new CopyOnWriteArrayList<>();

    // Create event
    @PostMapping
    public Event createEvent(@RequestBody EventDto dto, Principal principal) {
        Event event = eventService.createEvent(dto, principal);
        notifyClients("New event created: " + event.getName());
        return event;
    }

    // Update event
    @PutMapping("/{id}")
    public Event updateEvent(@PathVariable Long id, @RequestBody EventDto dto, Principal principal) {
        Event event = eventService.updateEvent(id, dto, principal);
        notifyClients("Event updated: " + event.getName());
        return event;
    }

    // Delete event
    @DeleteMapping("/{id}")
    public String deleteEvent(@PathVariable Long id, Principal principal) {
        eventService.deleteEvent(id, principal);
        notifyClients("Event deleted with ID: " + id);
        return "Event deleted";
    }

    // Get all events
    @GetMapping
    public List<Event> getAllEvents() {
        return eventService.getAllEvents();
    }

    // SSE endpoint
    @GetMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter streamEvents() {
        SseEmitter emitter = new SseEmitter(Long.MAX_VALUE);
        emitters.add(emitter);
        emitter.onCompletion(() -> emitters.remove(emitter));
        emitter.onTimeout(() -> emitters.remove(emitter));
        return emitter;
    }

    // Notify connected SSE clients
    private void notifyClients(String message) {
        List<SseEmitter> deadEmitters = new CopyOnWriteArrayList<>();
        emitters.forEach(emitter -> {
            try {
                emitter.send(SseEmitter.event().data(message));
            } catch (Exception e) {
                deadEmitters.add(emitter);
            }
        });
        emitters.removeAll(deadEmitters);
    }
}
