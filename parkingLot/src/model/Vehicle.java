package model;

import enums.VehicleType;

public abstract class Vehicle {
    private final String registrationNumber;
    private final String color;
    private final VehicleType vehicleType;

    public Vehicle(String registrationNumber, String color, VehicleType vehicleType){
        this.registrationNumber = registrationNumber;
        this.color = color;
        this.vehicleType = vehicleType;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public String getColor() {
        return color;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

}
