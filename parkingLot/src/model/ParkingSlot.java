package model;

import enums.SlotType;
import enums.VehicleType;

public class ParkingSlot {

    private final int slotNumber;
    private final SlotType slotType;
    private Vehicle parkedVehicle;

    public ParkingSlot(int slotNumber, SlotType slotType){
        this.slotNumber = slotNumber;
        this.slotType = slotType;
        this.parkedVehicle = null;
    }

    public boolean isAvailable(){
        return parkedVehicle == null;
    }

    public void parkVehicle(Vehicle vehicle){
        this.parkedVehicle = vehicle;
    }

    public void unparkVehicle(){
        this.parkedVehicle = null;
    }

    public SlotType getSlotType() {
        return slotType;
    }

    public int getSlotNumber() {
        return slotNumber;
    }

    public Vehicle getParkedVehicle() {
        return parkedVehicle;
    }
}
