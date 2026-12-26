// Dennis Adorku 
// 22438936
//q3

public class HourlyEmployee extends Employee {
    private double hourlyRate;
    private double hoursWorked;

    public hourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @override
    public double calculatePay() {
        if (hoursWorked <= 160) {
            return hoursWorked * hourlyRate;
        }
        return (160 * hourlyRate) + (hoursWorked - 160) * (hourlyRate * 1.5);
    }
    @override
    public String getRole() {
        return "Hourly";
    }

    public double getHoursWorked() {
        return hoursWorked;
    }
}