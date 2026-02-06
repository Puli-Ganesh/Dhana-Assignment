package com.care4edu.miniapp_marketplace.dto;

import java.time.LocalDate;

public class DailyCount {
    private LocalDate date;
    private int value;

    public DailyCount(LocalDate date, int value) {
        this.date = date;
        this.value = value;
    }

    public LocalDate getDate() { return date; }
    public int getValue() { return value; }
}
