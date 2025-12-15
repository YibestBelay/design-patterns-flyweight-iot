package com.smartcity.iot.flyweight;

/**
 * Concrete Flyweight for Air Quality Sensors
 */
public class AirQualitySensor implements SensorFlyweight {
    // Intrinsic state
    private final String sensorType;
    private final String manufacturer;
    private final String model;
    private final String[] pollutantsMeasured;
    private final String calibrationDate;

    private double currentAQI;

    public AirQualitySensor(String manufacturer, String model) {
        this.sensorType = "AIR_QUALITY";
        this.manufacturer = manufacturer;
        this.model = model;
        this.pollutantsMeasured = new String[]{"PM2.5", "PM10", "O3", "NO2", "SO2", "CO"};
        this.calibrationDate = "2024-02-20";
        this.currentAQI = 0.0;

        System.out.println("[FLYWEIGHT] Creating new AirQualitySensor: " +
                manufacturer + " " + model);
    }

    @Override
    public void display(String location, double reading, String timestamp) {
        this.currentAQI = reading;
        System.out.println("\n🌫️ AIR QUALITY SENSOR");
        System.out.println("├─ Location: " + location);
        System.out.println("├─ AQI: " + reading);
        System.out.println("├─ Timestamp: " + timestamp);
        System.out.println("├─ Model: " + model + " (" + manufacturer + ")");
        System.out.println("├─ Pollutants: " + String.join(", ", pollutantsMeasured));
        System.out.println("└─ Health Impact: " + getHealthImpact(reading));
    }

    @Override
    public String getSensorType() {
        return sensorType;
    }

    @Override
    public double getCurrentReading() {
        return currentAQI;
    }

    @Override
    public void updateReading(double newReading) {
        this.currentAQI = newReading;
    }

    private String getHealthImpact(double aqi) {
        if (aqi <= 50) return "✅ Good";
        else if (aqi <= 100) return "⚠️ Moderate";
        else if (aqi <= 150) return "🚨 Unhealthy for Sensitive Groups";
        else if (aqi <= 200) return "❗ Unhealthy";
        else if (aqi <= 300) return "‼️ Very Unhealthy";
        else return "☠️ Hazardous";
    }
}