package com.care4edu.miniapp_marketplace.service;

import com.care4edu.miniapp_marketplace.dto.DailyCount;
import com.care4edu.miniapp_marketplace.dto.InstalledAppResponse;
import com.care4edu.miniapp_marketplace.dto.StatsResponse;
import com.care4edu.miniapp_marketplace.entity.App;
import com.care4edu.miniapp_marketplace.entity.AppStat;
import com.care4edu.miniapp_marketplace.entity.InstalledApp;
import com.care4edu.miniapp_marketplace.repository.AppRepository;
import com.care4edu.miniapp_marketplace.repository.AppStatRepository;
import com.care4edu.miniapp_marketplace.repository.InstalledAppRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class MarketplaceService {

    private final AppRepository appRepository;
    private final InstalledAppRepository installedAppRepository;
    private final AppStatRepository appStatRepository;

    public MarketplaceService(AppRepository appRepository,
                              InstalledAppRepository installedAppRepository,
                              AppStatRepository appStatRepository) {
        this.appRepository = appRepository;
        this.installedAppRepository = installedAppRepository;
        this.appStatRepository = appStatRepository;
    }

    public void installApp(Long appId) {
        App app = appRepository.findById(appId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "App not found"));

        installedAppRepository.findByAppId(appId).ifPresent(existing -> {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "App already installed");
        });

        InstalledApp installed = new InstalledApp();
        installed.setApp(app);
        installed.setEnabled(false);
        installedAppRepository.save(installed);

        LocalDate today = LocalDate.now();

        AppStat stat = appStatRepository.findByAppIdAndStatDate(appId, today)
                .orElseGet(() -> {
                    AppStat s = new AppStat();
                    s.setApp(app);
                    s.setStatDate(today);
                    return s;
                });

        stat.setInstallsCount(stat.getInstallsCount() + 1);
        appStatRepository.save(stat);
    }

    public void enableApp(Long appId) {
        InstalledApp installed = installedAppRepository.findByAppId(appId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "App is not installed"));

        if (installed.isEnabled()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "App already enabled");
        }

        installed.setEnabled(true);
        installedAppRepository.save(installed);

        LocalDate today = LocalDate.now();
        App app = installed.getApp();

        AppStat stat = appStatRepository.findByAppIdAndStatDate(appId, today)
                .orElseGet(() -> {
                    AppStat s = new AppStat();
                    s.setApp(app);
                    s.setStatDate(today);
                    return s;
                });

        stat.setEnablesCount(stat.getEnablesCount() + 1);
        appStatRepository.save(stat);
    }

    public List<InstalledAppResponse> getInstalledApps() {
        return installedAppRepository.findAll().stream()
                .map(i -> new InstalledAppResponse(
                        i.getApp().getId(),
                        i.getApp().getName(),
                        i.getApp().getCategory(),
                        i.getApp().getIconUrl(),
                        i.isEnabled(),
                        i.getInstalledAt()
                ))
                .toList();
    }

    public StatsResponse getStats() {
        LocalDate end = LocalDate.now();
        LocalDate start = end.minusDays(6);

        List<AppStat> stats = appStatRepository.findByStatDateBetween(start, end);

        Map<LocalDate, Integer> installsMap = new HashMap<>();
        Map<LocalDate, Integer> enablesMap = new HashMap<>();

        for (AppStat s : stats) {
            installsMap.merge(s.getStatDate(), s.getInstallsCount(), Integer::sum);
            enablesMap.merge(s.getStatDate(), s.getEnablesCount(), Integer::sum);
        }

        List<DailyCount> installsLast7 = new ArrayList<>();
        List<DailyCount> enablesLast7 = new ArrayList<>();

        for (int i = 0; i < 7; i++) {
            LocalDate d = start.plusDays(i);
            installsLast7.add(new DailyCount(d, installsMap.getOrDefault(d, 0)));
            enablesLast7.add(new DailyCount(d, enablesMap.getOrDefault(d, 0)));
        }

        int enabled = (int) installedAppRepository.countByEnabledTrue();
        int disabled = (int) installedAppRepository.countByEnabledFalse();

        return new StatsResponse(installsLast7, enablesLast7, enabled, disabled);
    }
}
