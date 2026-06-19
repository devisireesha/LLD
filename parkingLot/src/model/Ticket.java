package model;

public class Ticket {
    private final String ticketId;
    private final ParkingSlot parkingSlot;
    private final Vehicle vehicle;

    public Ticket(String ticketId, ParkingSlot parkingSlot, Vehicle vehicle) {
        this.ticketId = ticketId;
        this.parkingSlot = parkingSlot;
        this.vehicle = vehicle;
    }

    public String getTicketId() {
        return ticketId;
    }

    public ParkingSlot getParkingSlot() {
        return parkingSlot;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }
}
