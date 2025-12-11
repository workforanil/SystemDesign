package strategyDesignPattern.solution;

public class Vehicle {
    DriveStrategy driveStrategy;

    public Vehicle(DriveStrategy driveStrategy) {
        this.driveStrategy = driveStrategy;
    }

    public DriveStrategy getdriveStrategy() {
        return this.driveStrategy;
    }
}
