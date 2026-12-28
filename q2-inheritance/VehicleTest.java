// Mohammed Mubarak Abdul-Nasir, 22439622, Question 2 - Inheritance

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = new Vehicle[4];

        vehicles[0] = new Trotro("GT-1234-24", 15, 2.00, "Circle - Madina");
        vehicles[1] = new Taxi("GR-5678-23", 3.00, true);
        vehicles[2] = new IntercityBus("GW-9012-22", 45, 15.00, "VIP Transport");
        vehicles[3] = new VipBus("GN-3456-21", 50, 20.00, "STC", true);

        double distance = 20.0;

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for %.0fkm: GHS %.2f%n", distance, v.calculateFare(distance));
            System.out.println();
        }
    }
}
