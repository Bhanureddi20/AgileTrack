
package com.bhanu.agiletrack.controller;

import org.springframework.web.bind.annotation.*;

import com.bhanu.agiletrack.dto.DashboardDTO;
import com.bhanu.agiletrack.service.DashboardService;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/project/{projectId}")
    public DashboardDTO getProjectDashboard(
            @PathVariable Long projectId) {

        return dashboardService.getProjectDashboard(projectId);
    }
}
