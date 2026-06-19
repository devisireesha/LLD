package commands;

import enums.VehicleType;
import model.ParkingLot;
import model.Vehicle;
import model.VehicleFactory;
import service.ParkingLotService;

public class CommandProcessor {

    private ParkingLotService service;

    public String process(String command) {
        String[] tokens = command.trim().split(" ");
        String action = tokens[0];

        switch (action) {
            case "create_parking_lot":
                return createParkingLot(tokens);
            case "park_vehicle":
                return parkVehicle(tokens);
            case "unpark_vehicle":
                return unparkVehicle(tokens);
            case "display":
                return display(tokens);
            case "exit":
                return null;
            default:
                return "Unknown command: " + action;
        }
    }

    // ── HANDLERS ──────────────────────────────────────────────────────

    private String createParkingLot(String[] tokens) {
        String lotId        = tokens[1];
        int numFloors       = Integer.parseInt(tokens[2]);
        int slotsPerFloor   = Integer.parseInt(tokens[3]);

        ParkingLot lot = new ParkingLot(lotId, numFloors, slotsPerFloor);
        service = new ParkingLotService(lot);

        return "Created parking lot with " + numFloors
                + " floors and " + slotsPerFloor + " slots per floor";
    }

    private String parkVehicle(String[] tokens) {
        VehicleType type = VehicleType.valueOf(tokens[1]);
        String regNo     = tokens[2];
        String color     = tokens[3];

        Vehicle vehicle = VehicleFactory.createVehicle(type, regNo, color);
        return service.parkVehicle(vehicle);
    }

    private String unparkVehicle(String[] tokens) {
        return service.unparkVehicle(tokens[1]);
    }

    private String display(String[] tokens) {
        if (service == null) return "Please create a parking lot first.";

        String displayType = tokens[1];

        // ← check FIRST before touching tokens[2]
        if (displayType.equals("all_free_slots")) {
            return service.displayAllFreeSlots();
        }

        // only reach here if tokens[2] is guaranteed to exist
        VehicleType type = VehicleType.valueOf(tokens[2]);

        switch (displayType) {
            case "free_count":      return service.displayFreeCount(type);
            case "free_slots":      return service.displayFreeSlots(type);
            case "occupied_slots":  return service.displayOccupiedSlots(type);
            default: return "Unknown display type: " + displayType;
        }
    }
}
