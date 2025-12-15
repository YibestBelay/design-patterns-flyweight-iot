# Flyweight Pattern - Smart City IoT Sensor Network

## 📖 Overview
Implementation of the **Flyweight Design Pattern** for optimizing memory usage in large-scale IoT sensor networks. Demonstrates how to manage 15,000+ sensors efficiently by sharing common configuration data.

## 🎯 Problem Solved
Smart cities deploy thousands of identical sensors. Traditional approach wastes memory by duplicating configuration data for each sensor. Flyweight pattern solves this by separating:
- **Intrinsic State**: Shared configuration (model, specs, calibration)
- **Extrinsic State**: Unique operational data (location, readings)

## 🏗️ Architecture

### Core Components:
1. **SensorFlyweight Interface** - Common operations
2. **Concrete Flyweights** - TemperatureSensor, AirQualitySensor
3. **SensorFactory** - Creates and caches flyweights
4. **SensorInstallation** - Client with extrinsic state
5. **SensorNetwork** - Manages the sensor network

### Memory Optimization: