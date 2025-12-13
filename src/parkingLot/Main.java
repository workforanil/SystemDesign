package parkingLot;

public class Main {
    public static void main(String[] args) {
        ParkingManagerFactory parkingManagerFactory = new ParkingManagerFactory();
        EntranceGate entranceGate = new EntranceGate("1", parkingManagerFactory);
        Vehicle vehicleOne = new Vehicle("RJ01PS002", VehicleType.TWO_WHEELER, "white");
        Ticket ticketOne = entranceGate.generateTicket(vehicleOne);
        Vehicle vehicleTwo = new Vehicle("RJ36AS001", VehicleType.FOUR_WHEELER, "Red");
        Ticket ticketTwo = entranceGate.generateTicket(vehicleTwo);
        Vehicle vehicleThree = new Vehicle("RJ10KJ031", VehicleType.TWO_WHEELER,  "black");
        Ticket ticketThree = entranceGate.generateTicket(vehicleThree);
        Vehicle vehicleFour = new Vehicle("RJ11KJ031", VehicleType.THREE_WHEELER,  "black");
        Ticket ticketFour = entranceGate.generateTicket(vehicleFour);
        try{
            IO.println(ticketOne.toString());
            Thread.sleep(3000);
            IO.println(ticketTwo.toString());
            Thread.sleep(5000);
            IO.println(ticketThree.toString());
            Thread.sleep(3000);
            IO.println(ticketFour.toString());
        } catch(InterruptedException e){
            e.printStackTrace();
        }
    }
}
