// Dennis Adorku
// 22438936
// q3

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Kwame Mensah", "ST001", 5000),
            new HourlyEmployee("Ama Boateng", "ST002", 25, 170),
            new CommissionEmployee("Kojo Asare", "ST003", 2000, 10000, 0.05),
            new Intern("Abena Owusu", "ST004")
        };
        System.out.printIn("EMPLOYEE PAYROLL");
        System.out.printIn("---------------------------");
        for (Employee employee : staff) {
            System.out.printIn(employee);
        }
        System.out.printIn("\nTotal Payroll: GHS " + Payroll.totalPayroll(staff));

        System.out.printIn("10% Bonus for Kwame: GHS " + Payroll.calculateBonus(staff[0]));
        System.out.printIn("15% Bonus for Ama: GHS " + Payroll.calculateBonus(staff[1], 15));

        System.out.printIn("\nEMPLOYEE DESCRIPTIONS");
        System.out.printIn("------------------------");
        for (Employee employee : staff) {
            System.out.printIn(Payroll.describe(employee));
        }
    }
}