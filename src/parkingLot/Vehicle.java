package parkingLot;

public class Vehicle {
    private final String vehicleNo;
    private final VehicleType vehicleType;
    private final String color;
    private Ticket ticket;

    public Vehicle(String vehicleNo, VehicleType vehicleType, String color) {
        this.vehicleNo = vehicleNo;
        this.vehicleType = vehicleType;
        this.color = color;
    }

    public String getVehicleNo() {
        return vehicleNo;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public Ticket getTicket() {
        return ticket;
    }
}
