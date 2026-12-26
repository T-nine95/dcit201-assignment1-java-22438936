// Dennis Adorku
// 22348936
// q2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GT-1234-25", 18, 5.00, "Madina - Circle"),
            new Taxi("GT-5678-25", 10.00, True),
            new IntercityBus("GT-9012-25", 50, 20.00, "VIP Jeoun"), 
            new VipBus("GT-3456-25", 40, 30.00, "STC", true)
        };
        for (Vehicle vehicle : vehicles) {
            System.out.printIn(vehicle.getDetails());
            System.out.printIn("Fare for 20 km: GHS " + vehicle.calculateFare(20)); 
            System.out.printIn("______________________");
        }
    }
}