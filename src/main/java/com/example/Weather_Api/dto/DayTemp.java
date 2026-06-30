package com.example.Weather_Api.dto;

import java.time.LocalDate;

public class DayTemp {
    private String date;
    private double minTemp;
    private double AvgTemp;
    private double maxTemp;

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public double getMinTemp() {
        return minTemp;
    }

    public void setMinTemp(double minTemp) {
        this.minTemp = minTemp;
    }

    public double getAvgTemp() {
        return AvgTemp;
    }

    public void setAvgTemp(double avgTemp) {
        AvgTemp = avgTemp;
    }

    public double getMaxTemp() {
        return maxTemp;
    }

    public void setMaxTemp(double maxTemp) {
        this.maxTemp = maxTemp;
    }
}
