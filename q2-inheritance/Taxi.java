// Dennis Adorku
// 22438936
// q2 
public class Taxi extends vehicle {
    private boolean airConditioned;

    public Taxi(String registrationNumber, double baseFare, boolean airConditioned) {
        super(registrationNumber, 4, baseFare); 
        this.airConditioned = airConditioned;
    }
    @override
    public double calculateFare(double distance) {
        double fare = super.calculateFare(distance);
        if (airConditioned) {
            fare = fare * 1.20;
        }
        return fare;
    }
    @override 
    public String getDetails() {
        return super.getDetails() + ", Air-conditioned: " + airConditioned;
    }
}