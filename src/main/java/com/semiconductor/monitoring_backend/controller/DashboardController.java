package com.semiconductor.monitoring_backend.controller;

import com.semiconductor.monitoring_backend.dto.DashboardSummary;
import com.semiconductor.monitoring_backend.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    @GetMapping("/summary")
    public DashboardSummary getDashboardSummary() {

        return dashboardService.getDashboardSummary();

    }

}