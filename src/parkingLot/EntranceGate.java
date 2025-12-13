package parkingLot;

import java.time.LocalTime;

public class EntranceGate {
    private final String gateNo;
    private final ParkingManagerFactory parkingManagerFactory;

    public EntranceGate(String gateNo, ParkingManagerFactory parkingManagerFactory) {
        this.gateNo = gateNo;
        this.parkingManagerFactory = parkingManagerFactory;
    }
    
    public ParkingSpot findSpot(VehicleType vehicleType) {
        ParkingManager parkingManager = parkingManagerFactory.getParkingManager(vehicleType);
        return parkingManager.findParkingSpace();
    }

    public ParkingSpot bookSpot(Vehicle vehicle) {
        return findSpot(vehicle.getVehicleType());
    }

    public Ticket generateTicket(Vehicle vehicle) {
        ParkingSpot parkingSpot = bookSpot(vehicle);
        parkingSpot.parkVehicle(vehicle);
        Ticket ticket = new Ticket();
        ticket.setTicketNo(String.valueOf((int) (Math.random() * 9000) + 1000));
        ticket.setEntryTime(LocalTime.now().toString());
        ticket.setParkingSpot(parkingSpot);
        ticket.setVehicle(vehicle);
        return ticket;
    }
}
