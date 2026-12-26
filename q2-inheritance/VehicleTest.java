// Name: REGINALD FIIFI OSEI-BONSU
// Student ID: 22492383
// Question 2

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
                new Trotro("GR-1234-24", 15, 3.00, "Madina - Circle"),
                new Taxi("GT-5678-23", 5.00, true),
                new IntercityBus("AS-9012-22", 50, 20.00, "STC"),
                new VipBus("GW-3456-24", 30, 20.00, "VIP Jeoun", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getClass().getSimpleName() + " -> " + v.getDetails());
            System.out.printf("  Fare for 20 km: GHS %.2f%n", v.calculateFare(20));
        }

        // a taxi without A/C gets no 20% increase
        Taxi plain = new Taxi("GN-1111-21", 5.00, false);
        System.out.println(plain.getDetails());
        System.out.printf("  Fare for 20 km: GHS %.2f%n", plain.calculateFare(20));

        IntercityBus bus = (IntercityBus) vehicles[2];
        System.out.println(bus.getRegistrationNumber() + " belongs to " + bus.getCompany()
                + " and seats " + bus.getCapacity());
    }
}
