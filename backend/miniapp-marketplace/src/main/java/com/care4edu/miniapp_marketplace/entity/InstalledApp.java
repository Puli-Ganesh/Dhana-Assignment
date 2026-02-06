package com.care4edu.miniapp_marketplace.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "installed_apps", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"app_id"})
})
public class InstalledApp {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "app_id", nullable = false)
    private App app;

    @Column(nullable = false)
    private boolean enabled = false;

    private LocalDateTime installedAt = LocalDateTime.now();

    // Getters/Setters
    public Long getId() { return id; }
    public App getApp() { return app; }
    public boolean isEnabled() { return enabled; }
    public LocalDateTime getInstalledAt() { return installedAt; }

    public void setId(Long id) { this.id = id; }
    public void setApp(App app) { this.app = app; }
    public void setEnabled(boolean enabled) { this.enabled = enabled; }
    public void setInstalledAt(LocalDateTime installedAt) { this.installedAt = installedAt; }
}
