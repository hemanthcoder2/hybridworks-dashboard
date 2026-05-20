package com.HybridWorks.Dashboard.Controller;

import com.HybridWorks.Dashboard.Entity.Dashboard;
import com.HybridWorks.Dashboard.Service.dashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/dashboard")
public class dasboardController {
    private dashboardService dashboardService;
    public dasboardController(dashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }


    @PostMapping("/")
    public Dashboard createDashboard(@RequestBody Dashboard dashboard){
        return dashboardService.saveDashboard(dashboard);
    }
}
