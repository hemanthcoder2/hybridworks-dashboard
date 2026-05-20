package com.HybridWorks.Dashboard.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="Dashboard")
public class Dashboard {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @Column(name="dashboard_name")
    private String dashboardName;

    @Column(name="description")
    private String dashboardDescription;
}
