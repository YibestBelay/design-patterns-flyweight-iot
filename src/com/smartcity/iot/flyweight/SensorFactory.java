package com.smartcity.iot.flyweight;

import java.util.HashMap;
import java.util.Map;

/**
 * Flyweight Factory
 * Creates and manages flyweight objects with caching
 */
public class SensorFactory {
    private static final Map<String, SensorFlyweight> sensorCache = new HashMap<>();
    private static int objectsCreated = 0;
    private static int cacheHits = 0;

    private SensorFactory() {} // Prevent instantiation

    /**
     * Get a sensor flyweight - creates if not exists, returns cached if exists
     */
    public static SensorFlyweight getSensor(String sensorKey) {
        if (sensorCache.containsKey(sensorKey)) {
            cacheHits++;
            System.out.println("[CACHE HIT] Reusing existing sensor: " + sensorKey);
            return sensorCache.get(sensorKey);
        }

        SensorFlyweight sensor = createSensor(sensorKey);
        sensorCache.put(sensorKey, sensor);
        objectsCreated++;
        return sensor;
    }

    private static SensorFlyweight createSensor(String sensorKey) {
        return switch(sensorKey) {
            case "TEMP-PRO-100" -> new TemperatureSensor("ClimateTech", "Pro-100");
            case "TEMP-BASIC-50" -> new TemperatureSensor("ClimateTech", "Basic-50");
            case "AQI-PRO-200" -> new AirQualitySensor("AirQuality Inc.", "Pro-200");
            case "AQI-STANDARD-100" -> new AirQualitySensor("AirQuality Inc.", "Standard-100");
            default -> throw new IllegalArgumentException("Unknown sensor type: " + sensorKey);
        };
    }

    public static void printFactoryStats() {
        System.out.println("\n 📊 FLYWEIGHT FACTORY STATISTICS");
        System.out.println("══════════════════════════════════════════");
        System.out.println("Total Objects Created: " + objectsCreated);
        System.out.println("Objects in Cache: " + sensorCache.size());
        System.out.println("Cache Hits: " + cacheHits);
        System.out.println("Memory Efficiency: " + calculateEfficiency() + "%");
        System.out.println("══════════════════════════════════════════");
    }

    private static double calculateEfficiency() {
        if (objectsCreated == 0) return 0;
        return 100.0 - ((sensorCache.size() * 100.0) / objectsCreated);
    }

    public static void clearCache() {
        sensorCache.clear();
        objectsCreated = 0;
        cacheHits = 0;
        System.out.println("[INFO] Sensor cache cleared!");
    }
}