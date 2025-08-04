package com.example.eventapp.controller;

import com.example.eventapp.entity.Ticket;
import com.example.eventapp.service.TicketService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/events")
public class TicketController {

    private final TicketService ticketService;

    // Create ticket (event owner only)
    @PostMapping("/{id}/tickets")
    public Ticket createTicket(@PathVariable Long id, @RequestBody TicketRequest request, Principal principal) {
        return ticketService.createTicket(id, request.getSeatNumber(), principal);
    }

    // View tickets for event
    @GetMapping("/{id}/tickets")
    public List<Ticket> viewTickets(@PathVariable Long id) {
        return ticketService.getTicketsByEvent(id);
    }

    // Purchase ticket (public)
    @PostMapping("/{id}/tickets/{ticketId}/purchase")
    public Ticket purchaseTicket(@PathVariable Long id,
                                 @PathVariable Long ticketId,
                                 @RequestParam(required = false) String purchaserUsername) {
        return ticketService.purchaseTicket(id, ticketId, purchaserUsername);
    }

    // Scan ticket (attendance)
    @PostMapping("/tickets/{ticketId}/scan")
    public Ticket scanTicket(@PathVariable Long ticketId) {
        return ticketService.scanTicket(ticketId);
    }

    @Data
    static class TicketRequest {
        private String seatNumber;
    }
}
