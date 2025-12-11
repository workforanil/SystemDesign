package strategyDesignPattern.problem;

public class OffRoadVehicle extends Vehicle{
    public void drive(){
        IO.println(this.getClass().getSimpleName() + ": driving capablity: Sport"); // DRY principle not following here...
    }
}
