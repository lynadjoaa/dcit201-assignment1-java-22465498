
// Name: Marilyn Dziedzorm Ayitey
// Student ID: 22465498
// Question 1: Encapsulation - Testing

public class WalletTest {

    public static void main(String[] args) {

        MoMoWallet wallet1 =
                new MoMoWallet("Ama Mensah", "0241234567", "1234");

        MoMoWallet wallet2 =
                new MoMoWallet("Kofi Mensah", "0559876543", "5678");

        System.out.println("===== MOBILE MONEY WALLET TEST =====");

        System.out.println("Valid deposit: " + wallet1.deposit(4000));

        System.out.println("Invalid deposit: " + wallet1.deposit(0));

        System.out.println("Wrong PIN withdrawal: "
                + wallet1.withdraw(500, "9999"));

        System.out.println("Successful withdrawal: "
                + wallet1.withdraw(500, "1234"));

        System.out.println("Successful transfer: "
                + wallet1.transfer(wallet2, 1000, "1234"));

        System.out.println("Withdrawal above balance: "
                + wallet1.withdraw(10000, "1234"));

        System.out.println("Withdrawal above daily limit: "
                + wallet1.withdraw(4000, "1234"));

        System.out.println("PIN change: "
                + wallet1.changePin("1234", "4321"));

        try {
            MoMoWallet wallet3 =
                    new MoMoWallet("Invalid User", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: " + e.getMessage());
        }

        System.out.println("\n===== FINAL WALLET DETAILS =====");
        System.out.println(wallet1);
        System.out.println(wallet2);

        System.out.println("\nWallet 1 transactions: "
                + wallet1.getTransactionCount());

        System.out.println("Wallet 2 transactions: "
                + wallet2.getTransactionCount());
    }
}
