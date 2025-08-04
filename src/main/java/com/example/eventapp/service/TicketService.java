package com.example.eventapp.service;

import com.example.eventapp.entity.Event;
import com.example.eventapp.entity.Ticket;
import com.example.eventapp.entity.User;
import com.example.eventapp.repository.EventRepository;
import com.example.eventapp.repository.TicketRepository;
import com.example.eventapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.security.Principal;
import java.util.List;

import org.springframework.cache.annotation.Cacheable;


@Service
public class TicketService {

    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private UserRepository userRepository;

    // Create ticket for event
    public Ticket createTicket(Long eventId, String seatNumber, Principal principal) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Event not found"));

        if (!event.getOwner().getUsername().equals(principal.getName())) {
            throw new RuntimeException("Unauthorized");
        }

        Ticket ticket = Ticket.builder()
                .event(event)
                .seatNumber(seatNumber)
                .purchased(false)
                .scanned(false)
                .build();

        return ticketRepository.save(ticket);
    }

    // View tickets for event
    @Cacheable(value = "tickets", key = "#eventId")
    public List<Ticket> getTicketsByEvent(Long eventId) {
        return ticketRepository.findByEventId(eventId);
    }

    // Purchase ticket (open to public)
    public Ticket purchaseTicket(Long eventId, Long ticketId, String purchaserUsername) {
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));

        if (!ticket.getEvent().getId().equals(eventId)) {
            throw new RuntimeException("Invalid ticket for event");
        }

        if (ticket.isPurchased()) {
            throw new RuntimeException("Ticket already purchased");
        }

        // Purchaser can be anonymous (no auth required)
        User purchaser = userRepository.findByUsername(purchaserUsername)
                .orElse(null); // Optional linkage

        ticket.setPurchased(true);
        ticket.setPurchasedBy(purchaser);

        return ticketRepository.save(ticket);
    }

    // Scan ticket (mark attendance)
    public Ticket scanTicket(Long ticketId) {
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));

        if (!ticket.isPurchased()) {
            throw new RuntimeException("Ticket not purchased yet");
        }

        ticket.setScanned(true);
        return ticketRepository.save(ticket);
    }
}
