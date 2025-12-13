package parkingLot;

import java.util.List;

public class FourWheelerParkingStrategy extends ParkingStrategy {
    @Override
    public ParkingSpot find(List<ParkingSpot> parkingSpots) {
        // Let say it will do some algorithms to find near about parking spot.
        return super.find(parkingSpots);
    }
}
