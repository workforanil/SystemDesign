package parkingLot;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ParkingManagerFactory {
    private final TwoWheelerParkingManager twoWheelerparkingManager = new TwoWheelerParkingManager(IntStream.range(0, 100)
            .mapToObj(i -> new ParkingSpot(i, 20))
            .toList(), new TwoWheelerParkingStrategy());
    private final FourWheelerParkingManager fourWheelerParkingManager = new FourWheelerParkingManager(IntStream.range(0, 100)
            .mapToObj(i -> new ParkingSpot(i, 40))
            .toList(), new TwoWheelerParkingStrategy());
    private final ThreeWheelerParkingManager threeWheelerParkingManager = new ThreeWheelerParkingManager(IntStream.range(0, 100)
            .mapToObj(i -> new ParkingSpot(i, 40))
            .toList(), new TwoWheelerParkingStrategy());

    public ParkingManager getParkingManager(VehicleType vehicleType) {

        return switch (vehicleType) {
            case TWO_WHEELER -> twoWheelerparkingManager;
            case FOUR_WHEELER -> fourWheelerParkingManager;
            case THREE_WHEELER -> threeWheelerParkingManager;
            default -> null;
        };
    }
}
