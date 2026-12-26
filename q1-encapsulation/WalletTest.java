// Name: Emmanuel Asiamah Essel | Student ID: 22476514 | Question 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet w1 = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet w2 = new MoMoWallet("Kwame Boateng", "0559876543", "4321");

        System.out.println("Valid deposit (6000): " + w1.deposit(6000.0));
        System.out.println("Invalid deposit (-50): " + w1.deposit(-50.0));

        System.out.println("Withdraw wrong PIN: " + w1.withdraw(100.0, "0000"));
        System.out.println("Valid withdraw (1500): " + w1.withdraw(1500.0, "1234"));

        System.out.println("Transfer to Kwame (2000): " + w1.transfer(w2, 2000.0, "1234"));
        System.out.println("Transfer to self: " + w1.transfer(w1, 100.0, "1234"));

        System.out.println("Withdraw > balance (5000): " + w1.withdraw(5000.0, "1234"));
        System.out.println("Withdraw breaks daily limit (2000): " + w1.withdraw(2000.0, "1234"));

        System.out.println("Change PIN (wrong old): " + w1.changePin("9999", "5678"));
        System.out.println("Change PIN (valid): " + w1.changePin("1234", "5678"));
        System.out.println("Withdraw with new PIN (100): " + w1.withdraw(100.0, "5678"));

        try {
            new MoMoWallet("Invalid User", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone: " + e.getMessage());
        }

        System.out.println("\n--- Final Wallet States ---");
        System.out.println(w1 + " | Transactions: " + w1.getTransactionCount());
        System.out.println(w2 + " | Transactions: " + w2.getTransactionCount());
    }
}
