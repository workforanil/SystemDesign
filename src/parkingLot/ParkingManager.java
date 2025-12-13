package parkingLot;

import java.util.List;

public class ParkingManager {
    private List<ParkingSpot> parkingSpots;
    private ParkingStrategy parkingStrategy;

    public ParkingManager(List<ParkingSpot> parkingSpots, ParkingStrategy parkingStrategy) {
        this.parkingSpots = parkingSpots;
        this.parkingStrategy = parkingStrategy;
    }

    public ParkingSpot findParkingSpace() {
        return parkingStrategy.find(parkingSpots);
    }

    public void addParkingSpot(ParkingSpot spot) {
        parkingSpots.add(spot);
    }

    public void removeParkingSpot(ParkingSpot spot) {
        parkingSpots.remove(spot);
    }

    public void removeParkingSpot(String id) {
        parkingSpots.removeIf(spot -> String.valueOf(spot.getId()).equals(id));
    }

    public void parkVehicle(Vehicle vehicle) {
        findParkingSpace().parkVehicle(vehicle);
    }

    public void removeVehicle(Vehicle vehicle) {
        for (ParkingSpot spot : parkingSpots) {
            if (spot.isParked() && spot.getVehicle().getVehicleNo().equals(vehicle.getVehicleNo())) {
                spot.removeVehicle();
            }
        }
    }
}
