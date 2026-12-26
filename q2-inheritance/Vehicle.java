// Dennis Adorku
// 22438936
// q2
public class Vehicle{
    private final String registrationNumber;
    private final int capacity;
    protected double baseFare;

    public static final double RATE_PER_KM = 1.50;

    public vehicle(String registrationNumber, int capacity, double baseFare) {
        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.baseFare = baseFare;
    }
    public final String getregistrationNumber() {
        return registrationNumber;
    }
    public final int getCapacity() {
        return capacity;
    }
    public double calculateFare(double distance) {
        return baseFare + (RATE_PER_KM * distance); 
    }
    public String getDetail() {
        return "registration: " + registrationNumber + ", Capacity: " + capacity;
    }
}