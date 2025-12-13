package parkingLot;

public class ParkingSpot {
    private final int id;
    private final Integer price;
    private Vehicle vehicle;
    private boolean isParked;

    public ParkingSpot(int id,  Integer price) {
        this.id = id;
        this.price = price;
    }

    public void parkVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
        this.isParked = true;
    }

    public void removeVehicle() {
        this.vehicle = null;
        this.isParked = false;
    }

    public int getId() {
        return id;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public boolean isParked() {
        return isParked;
    }

    public Integer getPrice() {
        return price;
    }
}
