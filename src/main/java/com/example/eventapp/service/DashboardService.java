package com.example.eventapp.service;

import com.example.eventapp.dto.DashboardInsightsDto;
import com.example.eventapp.repository.TicketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    @Autowired
    private TicketRepository ticketRepository;

    public DashboardInsightsDto getInsights() {
        long totalTickets = ticketRepository.count();
        long ticketsSold = ticketRepository.findAll().stream().filter(t -> t.isPurchased()).count();
        long activeAttendance = ticketRepository.findAll().stream().filter(t -> t.isScanned()).count();

        return new DashboardInsightsDto(totalTickets, ticketsSold, activeAttendance);
    }
}
