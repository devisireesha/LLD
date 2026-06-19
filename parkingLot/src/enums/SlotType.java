package enums;

public enum SlotType {
    CAR,
    BIKE,
    TRUCK;

    public static SlotType fromVehicleType(VehicleType vehicleType){
        return SlotType.valueOf(vehicleType.name());
        // Used in the code: VehicleType.CAR.name() → "CAR" → SlotType.valueOf("CAR") → SlotType.CAR
    }
}
