package com.example.eventapp.controller;

import com.example.eventapp.dto.DashboardInsightsDto;
import com.example.eventapp.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping("/insights")
    public DashboardInsightsDto getInsights() {
        return dashboardService.getInsights();
    }
}
