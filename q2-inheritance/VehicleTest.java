// Name: Ofei Alexander Kwasi
// Student ID: 22483354
// Question 2: Inheritance (Transport Fares)

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.00, "Madina - Circle"),
            new Taxi("GW-5678-24", 10.00, true),
            new Taxi("AS-9012-24", 10.00, false),
            new IntercityBus("GT-3456-24", 45, 25.00, "STC"),
            new VipBus("GE-7890-24", 35, 40.00, "VIP Jeoun", true)
        };

        double tripDistance = 20.0;

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("20 km Fare: GHS %.2f%n%n", v.calculateFare(tripDistance));
        }

        // Demonstrating getCompany() and getRegistrationNumber()
        IntercityBus bus = (IntercityBus) vehicles[3];
        System.out.println("Bus Reg: " + bus.getRegistrationNumber() + " | Operated by: " + bus.getCompany());
    }
}
