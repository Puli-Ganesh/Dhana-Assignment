package com.care4edu.miniapp_marketplace.controller;

import com.care4edu.miniapp_marketplace.dto.InstalledAppResponse;
import com.care4edu.miniapp_marketplace.dto.StatsResponse;
import com.care4edu.miniapp_marketplace.entity.App;
import com.care4edu.miniapp_marketplace.repository.AppRepository;
import com.care4edu.miniapp_marketplace.service.MarketplaceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class AppController {

    private final AppRepository appRepository;
    private final MarketplaceService marketplaceService;

    public AppController(AppRepository appRepository, MarketplaceService marketplaceService) {
        this.appRepository = appRepository;
        this.marketplaceService = marketplaceService;
    }

    @GetMapping("/apps")
    public List<App> getAllApps() {
        return appRepository.findAll();
    }

    @PostMapping("/apps/{appId}/install")
    public String install(@PathVariable Long appId) {
        marketplaceService.installApp(appId);
        return "Installed";
    }

    @PostMapping("/apps/{appId}/enable")
    public String enable(@PathVariable Long appId) {
        marketplaceService.enableApp(appId);
        return "Enabled";
    }

    @GetMapping("/apps/installed")
    public List<InstalledAppResponse> installedApps() {
        return marketplaceService.getInstalledApps();
    }

    @GetMapping("/stats")
    public StatsResponse stats() {
        return marketplaceService.getStats();
    }
}
