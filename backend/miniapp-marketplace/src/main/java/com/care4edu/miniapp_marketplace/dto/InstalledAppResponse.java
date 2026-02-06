package com.care4edu.miniapp_marketplace.dto;

import java.time.LocalDateTime;

public class InstalledAppResponse {
    private Long appId;
    private String name;
    private String category;
    private String iconUrl;
    private boolean enabled;
    private LocalDateTime installedAt;

    public InstalledAppResponse(Long appId, String name, String category, String iconUrl, boolean enabled, LocalDateTime installedAt) {
        this.appId = appId;
        this.name = name;
        this.category = category;
        this.iconUrl = iconUrl;
        this.enabled = enabled;
        this.installedAt = installedAt;
    }

    public Long getAppId() { return appId; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public String getIconUrl() { return iconUrl; }
    public boolean isEnabled() { return enabled; }
    public LocalDateTime getInstalledAt() { return installedAt; }
}
