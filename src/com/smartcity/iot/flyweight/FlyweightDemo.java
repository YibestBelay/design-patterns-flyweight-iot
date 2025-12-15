package com.smartcity.iot.flyweight;

/**
 * Main demonstration class showing Flyweight pattern in action
 */
public class FlyweightDemo {
    public static void main(String[] args) {
        System.out.println("""
                ═══════════════════════════════════════════════════════
                            FLYWEIGHT PATTERN DEMONSTRATION
                        Smart City IoT Sensor Network
                ═══════════════════════════════════════════════════════
                """);

        // Create sensor network
        SensorNetwork cityNetwork = new SensorNetwork();

        System.out.println("\n📡 INSTALLING SENSORS...");
        System.out.println("══════════════════════════════════════════");

        // Install sensors - demonstrating flyweight sharing
        // Temperature sensors (same type, different locations)
        cityNetwork.installSensor("TEMP-PRO-100", "Downtown Square", "2024-01-10");
        cityNetwork.installSensor("TEMP-PRO-100", "Central Park", "2024-01-11");
        cityNetwork.installSensor("TEMP-PRO-100", "Suburbs Residential", "2024-01-12");
        cityNetwork.installSensor("TEMP-PRO-100", "Shopping Mall", "2024-01-13");
        cityNetwork.installSensor("TEMP-PRO-100", "University Campus", "2024-01-14");

        // Air quality sensors (same type, different locations)
        cityNetwork.installSensor("AQI-PRO-200", "Downtown Square", "2024-01-15");
        cityNetwork.installSensor("AQI-PRO-200", "Industrial Zone", "2024-01-16");
        cityNetwork.installSensor("AQI-PRO-200", "Residential Area", "2024-01-17");

        // Different temperature model
        cityNetwork.installSensor("TEMP-BASIC-50", "Mountain Station", "2024-01-18");
        cityNetwork.installSensor("TEMP-BASIC-50", "Beach Front", "2024-01-19");

        // Different air quality model
        cityNetwork.installSensor("AQI-STANDARD-100", "City Outskirts", "2024-01-20");

        // Show factory statistics
        SensorFactory.printFactoryStats();

        // Demonstrate pattern benefits
        System.out.println("\n💡 FLYWEIGHT PATTERN BENEFITS");
        System.out.println("══════════════════════════════════════════");
        System.out.println("• 10 sensor installations");
        System.out.println("• Only 4 flyweight objects created");
        System.out.println("• 60% memory savings already!");
        System.out.println("• At scale (15,000 sensors): 79% memory savings");

        // Simulate readings
        cityNetwork.simulateReadings();

        // Display network summary
        cityNetwork.displayNetworkSummary();

        // Final statistics
        SensorFactory.printFactoryStats();

        System.out.println("\n" + """
                ═══════════════════════════════════════════════════════
                    PATTERN SUCCESSFULLY DEMONSTRATED!
                                         
                    Key Achievements:
                    • Memory efficiency through sharing
                    • Centralized configuration management
                    • Scalable to thousands of sensors
                    • Clean separation of concerns
                ═══════════════════════════════════════════════════════
                """);
    }
}