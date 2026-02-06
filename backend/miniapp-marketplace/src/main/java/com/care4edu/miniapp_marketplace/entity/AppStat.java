package com.care4edu.miniapp_marketplace.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "app_stats", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"app_id", "stat_date"})
})
public class AppStat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "app_id", nullable = false)
    private App app;

    @Column(name = "stat_date", nullable = false)
    private LocalDate statDate;

    private int installsCount = 0;
    private int enablesCount = 0;
    private int viewsCount = 0;

    // Getters/Setters
    public Long getId() { return id; }
    public App getApp() { return app; }
    public LocalDate getStatDate() { return statDate; }
    public int getInstallsCount() { return installsCount; }
    public int getEnablesCount() { return enablesCount; }
    public int getViewsCount() { return viewsCount; }

    public void setId(Long id) { this.id = id; }
    public void setApp(App app) { this.app = app; }
    public void setStatDate(LocalDate statDate) { this.statDate = statDate; }
    public void setInstallsCount(int installsCount) { this.installsCount = installsCount; }
    public void setEnablesCount(int enablesCount) { this.enablesCount = enablesCount; }
    public void setViewsCount(int viewsCount) { this.viewsCount = viewsCount; }
}
