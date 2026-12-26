// Dennis Adorku
// 22438936
// q2
public class Trotro extends Vehicle {
    private String route;

    public Trotro(String registrationNumber, int capacity, double baseFare, String route) {
        super(registrationNumber, capacity, baseFare);
        this.route = route;
    }
    @override
    public double calculateFare(double distance) {
        return baseFare + (0.80 * distance); 
    }
    @override 
    public String getDetails() {
        return super.getDetails() + ", Route: " + route;
    }
}