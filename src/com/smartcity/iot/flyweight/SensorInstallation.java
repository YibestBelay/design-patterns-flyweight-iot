package com.smartcity.iot.flyweight;

import java.util.UUID;

/**
 * Client class - stores extrinsic state
 * Each installation has unique data + reference to shared flyweight
 */
public class SensorInstallation {
    private final SensorFlyweight sensorConfig;  // Reference to flyweight
    private final String installationId;
    private final String location;
    private final String installationDate;
    private double lastReading;
    private String lastTimestamp;

    public SensorInstallation(String sensorTypeKey, String location, String installationDate) {
        this.sensorConfig = SensorFactory.getSensor(sensorTypeKey);
        this.installationId = "SENSOR-" + UUID.randomUUID().toString().substring(0, 8);
        this.location = location;
        this.installationDate = installationDate;
        this.lastReading = 0.0;
        this.lastTimestamp = "N/A";

        System.out.println("[INSTALLATION] Installed sensor " + installationId +
                " at " + location);
     }

    public void takeReading(double reading, String timestamp) {
        this.lastReading = reading;
        this.lastTimestamp = timestamp;
        sensorConfig.display(location, reading, timestamp);
    }

    public void displayInfo() {
        System.out.printf("│ %-15s │ %-25s │ %-12s │ %-10.2f │ %-19s │%n",
                installationId, location, sensorConfig.getSensorType(),
                lastReading, lastTimestamp);
    }

    // Getters
    public String getInstallationId() { return installationId; }
    public String getLocation() { return location; }
    public double getLastReading() { return lastReading; }
    public String getLastTimestamp() { return lastTimestamp; }
    public SensorFlyweight getSensorConfig() { return sensorConfig; }
}