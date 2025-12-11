package strategyDesignPattern.solution;

public class SportDrive implements DriveStrategy {
    @Override
    public void drive() {
        IO.println(this.getClass().getSimpleName() + ": driving Sports");
    }
}
