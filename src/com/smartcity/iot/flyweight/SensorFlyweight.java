package com.smartcity.iot.flyweight;

/**
 * Flyweight Interface
 * Declares methods that receive extrinsic state
 */
public interface SensorFlyweight {
    void display(String location, double reading, String timestamp);
    String getSensorType();
    double getCurrentReading();
    void updateReading(double newReading);}
