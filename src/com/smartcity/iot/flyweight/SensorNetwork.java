package com.smartcity.iot.flyweight;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Main client that manages the network of sensor installations
 */
public class SensorNetwork {
    private final List<SensorInstallation> installations;
    private final Random random;

    public SensorNetwork() {
        this.installations = new ArrayList<>();
        this.random = new Random();
    }

    public void installSensor(String sensorType, String location, String date) {
        SensorInstallation installation = new SensorInstallation(sensorType, location, date);
        installations.add(installation);
    }

    public void simulateReadings() {
        System.out.println("\n🔄 SIMULATING SENSOR READINGS");
        System.out.println("══════════════════════════════════════════");

        for (SensorInstallation installation : installations) {
            double reading = generateRealisticReading(installation.getLocation());
            String timestamp = generateTimestamp();
            installation.takeReading(reading, timestamp);

            try {
                Thread.sleep(100); // Simulate delay
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    private double generateRealisticReading(String location) {
        if (location.contains("Downtown")) {
            return 28.5 + random.nextDouble() * 5;
        } else if (location.contains("Park")) {
            return 22.0 + random.nextDouble() * 3;
        } else if (location.contains("Industrial")) {
            return 120 + random.nextDouble() * 50;
        } else {
            return 75 + random.nextDouble() * 30;
        }
    }

    private String generateTimestamp() {
        int hour = random.nextInt(24);
        int minute = random.nextInt(60);
        return String.format("2024-03-15 %02d:%02d:00", hour, minute);
    }

    public void displayNetworkSummary() {
        System.out.println("\n📋 SENSOR NETWORK SUMMARY");
        System.out.println("═══════════════════════════════════════════════════════════════════════════════════════");
        System.out.println("│ Installation ID  │ Location                  │ Type        │ Reading    │ Timestamp         │");
        System.out.println("├──────────────────┼───────────────────────────┼─────────────┼────────────┼───────────────────┤");

        for (SensorInstallation installation : installations) {
            installation.displayInfo();
         }

        System.out.println("═══════════════════════════════════════════════════════════════════════════════════════");
        System.out.println("Total Installations: " + installations.size());
    }
}