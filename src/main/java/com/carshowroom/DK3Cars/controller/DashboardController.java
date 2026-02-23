package com.carshowroom.DK3Cars.controller;

import org.springframework.web.bind.annotation.*;
import com.carshowroom.DK3Cars.service.DashboardService;
import com.carshowroom.DK3Cars.dto.DashboardResponseDTO;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    // GET dashboard data with stats and bookings
    @GetMapping
    public DashboardResponseDTO getDashboardData() {
        return dashboardService.getDashboardData();
    }

    // UPDATE booking status
    @PutMapping("/status/{id}")
    public Map<String, Object> updateBookingStatus(
            @PathVariable Long id,
            @RequestParam String status
    ) {
        return dashboardService.updateBookingStatus(id, status);
    }
}
