package service;

import enums.SlotType;
import enums.VehicleType;
import model.ParkingFloor;
import model.ParkingLot;
import model.ParkingSlot;
import model.Vehicle;

import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class ParkingLotService {

    private final ParkingLot parkingLot;

    public ParkingLotService(ParkingLot parkingLot){
        this.parkingLot = parkingLot;
    }

    // PARK
    public String parkVehicle(Vehicle vehicle){
        for(ParkingFloor floor : parkingLot.getFloors()){
            Optional<ParkingSlot> slot = findFirstAvailableSlot(floor, vehicle.getVehicleType());
            if(slot.isPresent()){
                ParkingSlot parkingSlot = slot.get();
                parkingSlot.parkVehicle(vehicle);
                return "Parked vehicle, Ticket ID: " + generateTicketId(floor, parkingSlot);
            }
        }
        return "Parking Lot Full";
    }

    public String unparkVehicle(String ticketId){
        String[] parts = ticketId.split("_");
        if(parts.length != 3) return "Invalid Ticket";

        try{
            int floorNumber = Integer.parseInt(parts[1]);
            int slotNumber = Integer.parseInt(parts[2]);

            Optional<ParkingFloor> floor = getFloor(floorNumber);
            if(floor.isEmpty()) return "Invalid Ticket";

            Optional<ParkingSlot> slot = getSlot(floor.get(), slotNumber);
            if(slot.isEmpty() || slot.get().isAvailable()){
                return "Invalid Ticket";
            }

            Vehicle vehicle = slot.get().getParkedVehicle();
            slot.get().unparkVehicle();
            return "Unparked vehicle with registration Number: " + vehicle.getRegistrationNumber() + "and Color: " + vehicle.getColor();
        }catch(NumberFormatException e){
            return "Invalid Ticket";
        }
    }

    public String displayFreeCount(VehicleType vehicleType){
        StringBuilder sb = new StringBuilder();
        SlotType slotType = SlotType.fromVehicleType(vehicleType);

        for(ParkingFloor floor : parkingLot.getFloors()){
            long count = floor.getSlots().stream() //getSlots() returns a List<ParkingSlot>. Calling .stream() on it converts that list into a pipeline — a sequence of elements you can filter, transform, and reduce without a manual loop. Nothing executes yet at this point. You're just declaring intent.
                    .filter(s -> s.getSlotType() == slotType && s.isAvailable())
                    .count();
//            This is a lambda — s represents each ParkingSlot one at a time. The filter keeps only slots that pass both conditions:
//            s.getSlotType() == slotType — is this a slot for the right vehicle type? (e.g. only CAR slots when counting for CAR)
//            s.isAvailable() — is the slot currently empty?
//== works here because SlotType is an enum — enums are singletons, so two references to SlotType.CAR are always the same object in memory. For regular objects you'd use .equals().

            sb.append("No. of free slots for ").append(vehicleType).append(" on Floor ").append(floor.getFloorNumber()).append(": ").append(count).append("\n"); //toString() converts the buffer to a String. trim() removes the trailing \n that the last iteration added — otherwise the output would have a blank line at the end which won't match the expected output.
        }
        return sb.toString().trim();

        //"I loop over each floor in order. For each floor I open a stream on its slot list, filter down to only slots matching the requested vehicle type that are also available, and call count() to get the number. I use StringBuilder to accumulate one output line per floor, and trim the final newline before returning. I use == on the enum comparison because enums are singletons — the same constant is always the same object."
    }
    
    public String displayFreeSlots(VehicleType vehicleType){
        return displaySlots(vehicleType, "Free slots for ", ParkingSlot::isAvailable);
    }
    
    public String displayOccupiedSlots(VehicleType vehicleType){
        return displaySlots(vehicleType, "Occupied slots for ", (ParkingSlot s) -> {
            return !s.isAvailable();
        });
        //Predicate<ParkingSlot> isOccupied = s -> !s.isAvailable();
        //return displaySlots(vehicleType, "Occupied slots for ", isOccupied);
    }

    private String displaySlots(VehicleType vehicleType, String label, Predicate<ParkingSlot> filter) {
        StringBuilder sb = new StringBuilder();
        SlotType slotType = SlotType.fromVehicleType(vehicleType);

        for(ParkingFloor floor : parkingLot.getFloors()){
            List<Integer> slots = floor.getSlots().stream()
                    .filter(s->s.getSlotType()==slotType)
                    .filter(filter)
                    .map(ParkingSlot::getSlotNumber)
                    .collect(Collectors.toList());
            sb.append(label).append(vehicleType).append("on floor ").append(floor.getFloorNumber())
                    .append(": ").append(join(slots)).append("\n");
        }
        return sb.toString().trim();
    }

    public String displayAllFreeSlots() {
        StringBuilder sb = new StringBuilder();

        for (ParkingFloor floor : parkingLot.getFloors()) {
            sb.append("Floor ").append(floor.getFloorNumber()).append(":\n");

            for (VehicleType vehicleType : VehicleType.values()) {
                SlotType slotType = SlotType.fromVehicleType(vehicleType);

                List<Integer> freeSlots = floor.getSlots().stream()
                        .filter(s -> s.getSlotType() == slotType && s.isAvailable())
                        .map(ParkingSlot::getSlotNumber)
                        .collect(Collectors.toList());

                sb.append("  ").append(vehicleType)
                        .append(": ").append(freeSlots.isEmpty() ? "No free slots" : join(freeSlots))
                        .append("\n");
            }
        }
        return sb.toString().trim();
    }

    private String join(List<Integer> numbers){
        return numbers.stream().map(String::valueOf).collect(Collectors.joining(","));
    }

    private Optional<ParkingFloor> getFloor(int floorNumber) {
        return parkingLot.getFloors().stream()
                .filter(f -> f.getFloorNumber() == floorNumber)
                .findFirst();
    }

    private Optional<ParkingSlot> getSlot(ParkingFloor parkingFloor, int slotNumber) {
        return parkingFloor.getSlots().stream()
                .filter(s -> s.getSlotNumber() == slotNumber)
                .findFirst();
    }

    private String generateTicketId(ParkingFloor floor, ParkingSlot parkingSlot) {
        return parkingLot.getId() + "_" + floor.getFloorNumber() + "_" + parkingSlot.getSlotNumber();
    }

    private Optional<ParkingSlot> findFirstAvailableSlot(ParkingFloor floor, VehicleType vehicleType) {
        SlotType slotType =SlotType.fromVehicleType(vehicleType);
        return floor.getSlots().stream()
                .filter(s->s.getSlotType() == slotType && s.isAvailable())
                .findFirst();
    }


}
