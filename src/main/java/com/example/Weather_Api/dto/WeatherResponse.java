package com.example.Weather_Api.dto;

public class WeatherResponse {
    private String city;
    private String condition;
    private Double temprature;
    private String country;
    private  String region;



    public WeatherResponse() {
    }

    public WeatherResponse(String city, String condition, Double temprature, String country, String region) {
        this.city = city;
        this.condition = condition;
        this.temprature = temprature;
        this.country = country;
        this.region = region;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public Double getTemprature() {
        return temprature;
    }

    public void setTemprature(Double temprature) {
        this.temprature = temprature;
    }
}
