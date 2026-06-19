package model;

import enums.VehicleType;

public class VehicleFactory {

        public static Vehicle createVehicle(VehicleType type, String regNo, String color) {
            switch (type) {
                case CAR:   return new Car(regNo, color);
                case BIKE:  return new Bike(regNo, color);
                case TRUCK: return new Truck(regNo, color);
                default: throw new IllegalArgumentException("Unknown vehicle type: " + type);
            }
        }
}
