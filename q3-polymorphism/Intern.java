// Dennis Adorku
// 22438936
// q3 

public class Intern extends Employee {
    public Intern(String name, String staffId) {
        super(name, staffId, 1200.00);
    }

    @override 
    public String getRole() {
        return "Intern"; 
    }
}