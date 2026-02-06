package com.care4edu.miniapp_marketplace.dto;

import java.util.List;

public class StatsResponse {
    private List<DailyCount> installsLast7Days;
    private List<DailyCount> enablesLast7Days;
    private int enabledApps;
    private int disabledApps;

    public StatsResponse(List<DailyCount> installsLast7Days,
                         List<DailyCount> enablesLast7Days,
                         int enabledApps,
                         int disabledApps) {
        this.installsLast7Days = installsLast7Days;
        this.enablesLast7Days = enablesLast7Days;
        this.enabledApps = enabledApps;
        this.disabledApps = disabledApps;
    }

    public List<DailyCount> getInstallsLast7Days() { return installsLast7Days; }
    public List<DailyCount> getEnablesLast7Days() { return enablesLast7Days; }
    public int getEnabledApps() { return enabledApps; }
    public int getDisabledApps() { return disabledApps; }
}
