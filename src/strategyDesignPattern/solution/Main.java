package strategyDesignPattern.solution;

public class Main {
    public static void main(String[] args) {
        SportDrive sportDrive = new SportDrive();
        NormalDrive normalDrive = new NormalDrive();

        Vehicle sportsVehicle = new SportsVehicle(sportDrive);
        Vehicle offRoadVehicle = new OffRoadVehicle(sportDrive);
        Vehicle passengerVehicle = new PassengerVehicle(normalDrive);

        sportsVehicle.driveStrategy.drive();
        offRoadVehicle.driveStrategy.drive();
        passengerVehicle.driveStrategy.drive();
    }
}
