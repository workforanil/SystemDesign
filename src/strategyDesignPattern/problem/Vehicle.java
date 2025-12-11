package strategyDesignPattern.problem;

public class Vehicle {
    public void drive(){
        IO.println(this.getClass().getSimpleName() + ": driving capablity: Normal");
    }
}
