package liskovSubstitutionPrinciple.solution;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Vehicle> vehicles = new ArrayList<Vehicle>();
        vehicles.add(new MotorCycle());
        vehicles.add(new Bycycle());
        vehicles.add(new Car());

        for(Vehicle vehicle : vehicles){
            IO.println(vehicle.getNumberOfWheels().toString());
        }

        List<EngineVehicle> engineVehicles = new ArrayList<>();
        engineVehicles.add(new MotorCycle());
        engineVehicles.add(new Car());

        for(EngineVehicle engineVehicle : engineVehicles){
            IO.println(engineVehicle.hasEngine());
        }
    }
}
