package com.smartcity.iot.flyweight;

/**
 * Concrete Flyweight for Temperature Sensors
 * Stores intrinsic state (shared configuration)
 */
public class TemperatureSensor implements SensorFlyweight {
    // Intrinsic state - shared across all temperature sensors
    private final String sensorType;
    private final String manufacturer;
    private final String model;
    private final double minRange;
    private final double maxRange;
    private final String unit;
    private final String calibrationDate;

    private double currentReading;

    public TemperatureSensor(String manufacturer, String model) {
        this.sensorType = "TEMPERATURE";
        this.manufacturer = manufacturer;
        this.model = model;
        this.minRange = -50.0;
        this.maxRange = 150.0;
        this.unit = "°C";
        this.calibrationDate = "2024-01-15";
        this.currentReading = 0.0;

        System.out.println("[FLYWEIGHT] Creating new TemperatureSensor: " +
                manufacturer + " " + model);
    }

    @Override
    public void display(String location, double reading, String timestamp) {
        this.currentReading = reading;
        System.out.println("\n🌡️ TEMPERATURE SENSOR");
        System.out.println("├─ Location: " + location);
        System.out.println("├─ Reading: " + reading + " " + unit);
        System.out.println("├─ Timestamp: " + timestamp);
        System.out.println("├─ Model: " + model + " (" + manufacturer + ")");
        System.out.println("├─ Range: " + minRange + " to " + maxRange + " " + unit);
        System.out.println("└─ Status: " + getStatus(reading));
    }

    @Override
    public String getSensorType() {
        return sensorType;
    }

    @Override
    public double getCurrentReading() {
        return currentReading; }

    @Override
    public void updateReading(double newReading) {
        this.currentReading = newReading;
    }

    private String getStatus(double reading) {
        if (reading < 0) return "❄️ FREEZING";
        else if (reading < 10) return "🥶 COLD";
        else if (reading < 25) return "😊 COMFORTABLE";
        else if (reading < 35) return "😅 WARM";
        else return "🔥HOT";
    }
}