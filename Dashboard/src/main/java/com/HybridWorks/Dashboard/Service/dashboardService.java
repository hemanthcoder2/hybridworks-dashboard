package com.HybridWorks.Dashboard.Service;

import com.HybridWorks.Dashboard.Entity.Dashboard;
import com.HybridWorks.Dashboard.Repository.dashboardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class dashboardService {
    private dashboardRepository dashboardRepository;

    public dashboardService(dashboardRepository dashboardRepository) {
        this.dashboardRepository = dashboardRepository;
    }
    public Dashboard saveDashboard(Dashboard dashboard) {
        return dashboardRepository.save(dashboard);
    }
}
