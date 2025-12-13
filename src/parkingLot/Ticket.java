package parkingLot;

public class Ticket {
    private String ticketNo;
    private String entryTime;
    private Vehicle  vehicle;
    private ParkingSpot  parkingSpot;

    public String getTicketNo() {
        return ticketNo;
    }

    public void setTicketNo(String ticketNo) {
        this.ticketNo = ticketNo;
    }

    public String getEntryTime() {
        return entryTime;
    }

    public void setEntryTime(String entryTime) {
        this.entryTime = entryTime;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public ParkingSpot getParkingSpot() {
        return parkingSpot;
    }

    public void setParkingSpot(ParkingSpot parkingSpot) {
        this.parkingSpot = parkingSpot;
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "ticketNo='" + ticketNo + '\'' +
                ", entryTime='" + entryTime + '\'' +
                ", vehicle=" + vehicle.getVehicleNo() +
                ", parkingSpot=" + parkingSpot.getId() +
                ", vehicleType=" + vehicle.getVehicleType() +
                '}';
    }
}
