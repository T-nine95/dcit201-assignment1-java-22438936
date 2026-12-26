// Dennis Adorku
// 22438936
// q1
public class MoMoWallet{
    private String ownerName;
    private final String phoneNumber;
    private String pin; 
    private double balance; 
    private double withdrawnToday;
    private int transactionCount;
    public static final double DAILY_LIMIT = 5000.0;
public MoMoWallet (String ownerName, String phoneNumber, String pin){
    if (phoneNumber == null || !phoneNumber.matches ("\\d{9}")) {
        throw new IllegalArgumentException ("Invalid phone number"); 
    }
    if (pin == null || !pin.matches("\\d{4}")) {
        throw new IllegalArgumentException ("Invalid PIN");
    }
    this.ownerName = ownerName;
    this.phoneNumber = phoneNumber;
    this.pin = pin;
    this.balnace = 0;
}
public boolean deposit (double amount) {
    if (amount <= 0) {
        return false; 
    }
    balance += amount;
    transactionCount++;

    return true;
}
public boolean withdraw(double amount, String pin) {
    if (!this.pin.equals(pin)) {
        return false;
    }
    if (amount <= 0 || amount > balance) {
        return false;
    }
    if (withdrawnToday + amount > DAILY_LIMIT) {
        return false;
    }
    balance -= amount;
    withdrawnToday += amount;
    transactionCount++;
    return true;
}
public boolean transfer(MoMoWallet to, double amount, String pin) {
    if (to = null || to == this) {
        return false; 
    }
    if (this.withdraw(amount, pin)) {
        to.deposite(amount);
        return true;
    }
    return false; 
}
public boolean changePin(String oldPin, String newPin) {
    if (!this.pin.equals(oldPin)) {
        return false;
    }
    if (newPin == null || !newPin.matches("\\d{4}")) {
        return false;
    }
    this.pin = newPin;
    return true;
}
public String getOwnerName() {
    return ownerName; 

}
public String getPhoneNumber() {
    return phoneNumber; 

}
public double getBalance() {
    return balance; 

}
public int getTransactionCount() {
    return transactionCount; 

}
public String getMaskedPhone() {
    return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
}
@override
public String toString() {
    return ownerName + " (" + getMaskedPhone() + "): GHS " + String.Format("%.2f", balance); 
}
}
