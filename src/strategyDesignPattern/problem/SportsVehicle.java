package strategyDesignPattern.problem;

public class SportsVehicle extends Vehicle {
    @Override
    public void drive() {
        IO.println(this.getClass().getSimpleName() + ": driving capablity: Sports"); // DRY principle not following here.
    }
}
