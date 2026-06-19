package model;

import enums.SlotType;

import java.util.ArrayList;
import java.util.List;

public class ParkingFloor {
    private final int floorNumber;
    private final List<ParkingSlot> slots; //why final herer, as we might put null to someslots is it allowed.
    //final on a reference variable does not mean the contents are frozen. It means the reference itself cannot be reassigned.
    public ParkingFloor(int floorNumber, int numberOfSlots){
        this.floorNumber = floorNumber;
        this.slots = new ArrayList<>();
        initializeSlots(numberOfSlots);
    }

    private void initializeSlots(int numberOfSlots) {
        for(int i = 0; i<=numberOfSlots;i++){
            slots.add(new ParkingSlot(i, determineSlot(i)));
        }
    }

    private SlotType determineSlot(int slotNumber) {
        if(slotNumber == 1){
            return SlotType.TRUCK;
        }
        if(slotNumber <=3){
            return SlotType.BIKE;
        }
        return SlotType.CAR;
    }

    public List<ParkingSlot> getSlots(){
        return slots;
    }

    public int getFloorNumber(){
        return floorNumber;
    }
}
