// Dennis Adorku 
// 22438936
// q2
public class VipBus extends IntercityBus {
    private boolean hasWifi;

    public VipBus(String registrationNumber, int capacity, double baseFare, String company, boolean hasWifi) {
        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi; 
    }
    @override 
    public double calculateFare(double distance) {
        return super.calculateFare(distance) * 1.5;
    }
    @override
    public String getDetails() {
        return super.getDetails() + ", Wi-Fi: " + hasWifi;
    }
}