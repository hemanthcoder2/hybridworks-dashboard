package com.HybridWorks.Dashboard.Repository;

import com.HybridWorks.Dashboard.Entity.Dashboard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface dashboardRepository extends JpaRepository<Dashboard,Long> {

}
