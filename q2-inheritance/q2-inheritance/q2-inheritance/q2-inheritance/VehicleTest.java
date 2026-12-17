
// Name: Marilyn Dziedzorm Ayitey
// Student ID: 22465498
// Question 2: Inheritance

public class VehicleTest {

    public static void main(String[] args) {

        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.00, "Accra-Madina"),

            new Taxi("GR-5678-25", 10.00, true),

            new IntercityBus("GR-9012-26", 50, 20.00, "STC"),

            new VipBus("GR-3456-27", 40, 30.00, "VIP Jeoun", true)
        };

        double distance = 20;

        for (Vehicle vehicle : vehicles) {

            System.out.println(vehicle.getDetails());

            System.out.println(
                "Fare for " + distance + " km: GHS "
                + String.format("%.2f", vehicle.calculateFare(distance))
            );

            System.out.println("----------------------------");
        }
    }
}
