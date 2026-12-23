// ADJEI DEGRAFT - 22475837 - Question 2

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = new Vehicle[4];
        vehicles[0] = new Trotro("GT-1234-24", 15, 2.0, "Circle - Achimota");
        vehicles[1] = new Taxi("GT-5678-24", 5.0, true);
        vehicles[2] = new IntercityBus("GT-9012-24", 45, 20.0, "VIP Transport");
        vehicles[3] = new VipBus("GT-3456-24", 40, 25.0, "STC", true);

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.println("Fare for 20km: " + v.calculateFare(20));
            System.out.println();
        }
    }
}
