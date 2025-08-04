package com.example.eventapp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DashboardInsightsDto {
    private long totalTickets;
    private long ticketsSold;
    private long activeAttendance;
}
