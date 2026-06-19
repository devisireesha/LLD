package model;

import java.util.ArrayList;
import java.util.List;

public class ParkingLot {
    private final String id;
    private List<ParkingFloor> floors;

    public ParkingLot(String id, int numberFloors, int slotsPerFloor){
        this.id = id;
        this.floors = new ArrayList<>();
        for(int i = 0; i<= numberFloors;i++){
            floors.add(new ParkingFloor(i, slotsPerFloor));
        }
    }

    public String getId(){
        return id;
    }

    public List<ParkingFloor> getFloors(){
        return floors;
    }
}
