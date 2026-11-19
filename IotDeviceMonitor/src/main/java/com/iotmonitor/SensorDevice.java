package com.iotmonitor;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.property.SimpleBooleanProperty;

public class SensorDevice {

    private String deviceId;
    private StringProperty name;
    
    private final DoubleProperty temperature =
        new SimpleDoubleProperty(0.0);

    private final BooleanProperty connected =
        new SimpleBooleanProperty(true);
    
    public void setDeviceId(String s) {
        deviceId = s;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceName(String n) {
        this.name = new SimpleStringProperty(n);
    }

    public StringProperty nameProperty() {
        return name;
    }

    public void setTemperature(double t) {
        temperature.set(t);
    }

    public Double getTemperature() {
        return temperature.get();
    }

    public DoubleProperty temperatureProperty() {
       return temperature;
}

    public boolean isConnected(){
        return connected.get();
    }

    public void setConnected(boolean c) {
        connected.set(c);
    }

    public BooleanProperty connectedProperty() {
        return connected;
    }

    @Override
    public String toString() {
        return "Device ID: " + deviceId +
               ", Device Name: " + name +
               ", Temperature (C): " + temperature +
               ", Connected: " + connected;
    }

    SensorDevice(String s, String n) {

        System.out.println("SensorDevice");

        deviceId = s;
        this.name = new SimpleStringProperty(n);        
        //connected.set(true);
    }
}
