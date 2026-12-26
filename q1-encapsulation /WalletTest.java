// Dennis Adorku 
// 22438936
// q1 

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet wallet1 = new MoMoWallet("Dennis Adorku", "0530209714", "1234");
        MoMoWallet wallet2 = new MoMoWallet("Ama Mensah", "0243675389", "3421");
        System.out.printIn("WALLET TESTING"); 
        System.out.printIn("__________________");
        System.out.printIn("\n--- DEPOSITE TEST ---");
        System.out.printIn("Valid deposit: " + wallet.deposit(2000));
        System.out.printIn("Invalid deposit: " + wallet.deposit(-500));
        System.out.printIn("Wallet 1 balance: GHS " + wallet1.getBalance());

        System.out.printIn("\n--- WITHDRAWAL TESTS ---");
        System.out.printIn("Wrong PIN withdrawal: " + wallet1.withdraw(500, "9999"));
        System.out.printIn("Successful withdrawal: " + wallete1.withdraw(500, "1234"));
        System.out.printIn("Withdrawal exceeding balance: " + wallet1.withdraw(5000, "1234"));
        System.out.printIn("wallet 1 balance: GHS " + wallet.getBalance());

        System.out.printIn("\n--- TRANSFER TEST ---");
        System.out.printIn("Successful transfer: + " wallet1.transfer(wallet2, 300, "1234"));
        System.out.printIn("Transfer with wrong PIN: + " wallet1.transfer(wallet2, 200, "9999"));
        System.out.printIn("Transfer to same wallet: + " wallet.transfer(wallet1, 100, "1234"));
        System.out.printIn("Wallet 1 balance: GHS " + wallet1.getBalance());
        System.out.printIn("Wallet 2 balance: GHS " + wallet2.getBalance());

        System.out.printIn("\n--- DAILY LIMIT TEST ---");
        wallet.deposit(5000);
        System.out.printIn("withdrawal exceeds daily limit: " + wallet.withdraw(4300, "1234"));
        System.out.printIn("Wallet 1 balance: GHS " + wallet1.getBalance());

        System.out.printIn("\n--- PIN CHANGE TEST ---");
        System.out.printIn("Successful PIN change: " + wallet1.changePin("1234", "4321"));
        System.out.printIn("withdrawal with old PIN: " + wallet1.withdraw(100, "4321"));
        System.out.printIn("Withdrawal with new PIN: " + wallet1.withdraw(100, "4321"));

        System.out.printIn("\n--- INVALID PHONE TEST ---");
        try{
            MoMoWallet wallet3 = new MoMoWallet("Kofi Mensah", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.printIn("Invalid phone number rejected: " + e.getMessage());
        }
        System.out.printIn("\n--- FINAL WALLET DETAILS ---");
        System.out.printIn(wallet1);
        System.out.printIn(wallet2);
        System.out.printIn("wallet 1 transactions: " + wallet1.getTransactionCount());
        System.out.printIn("wallet 2 transactions: " + wallet2.getTransactionCount());
    }
}