package strategyDesignPattern.solution;

public class NormalDrive implements DriveStrategy{
    @Override
    public void drive() {
        IO.println(this.getClass().getSimpleName() + ": driving Normal");
    }
}
