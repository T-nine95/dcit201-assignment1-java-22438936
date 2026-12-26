// Dennis Adorku 
// 22438936
// q2
public class IntercityBus extends vehicle {
    private String company;

    public IntercityBus(String registrationNumber, int capacity, double baseFare, String company) {
        super(registrationNumber, capacity, baseFare); 
        this.company = company;
    }
    public String getCompany() {
        return company;
    }
    @override
    public String getDetails() {
        return super.getDetails() + ", Company: " + company;
    }
}