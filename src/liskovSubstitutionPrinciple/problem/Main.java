package liskovSubstitutionPrinciple.problem;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Vehicle> vehicles = new ArrayList<>();
        vehicles.add(new MotorCycle());
        vehicles.add(new Car());
        vehicles.add(new Bycycle()); // Will give null;

        for (Vehicle vehicle : vehicles) {
            IO.println(vehicle.hasEngine().toString()); // Will get null pointer issue
        }
    }
}
