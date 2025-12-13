package parkingLot;

import java.util.List;

public class ParkingStrategy {
    public ParkingSpot find(List<ParkingSpot> parkingSpots) {
        for(ParkingSpot spot : parkingSpots){
            if(!spot.isParked())
                return spot;
        }
        return null;
    }
}
