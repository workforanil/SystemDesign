package parkingLot;

import java.util.List;

public class TwoWheelerParkingManager extends ParkingManager {

    public TwoWheelerParkingManager(List<ParkingSpot> parkingSpots, ParkingStrategy parkingStrategy) {
        super(parkingSpots, parkingStrategy);
    }
}
