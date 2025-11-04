package com.example.weather_api;

public class Weather {
    private String city;
    private double temperature;
    private String unit;
    private String description;

    public Weather() { //Default constructor
    }

    public Weather(String city, double temperature, String unit, String description) {
        this.city = city;
        this.temperature = temperature;
        this.unit = unit;
        this.description = description;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public double getTemperature() {
        return temperature;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

}
