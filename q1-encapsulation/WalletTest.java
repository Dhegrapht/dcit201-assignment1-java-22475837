// ADJEI DEGRAFT - 22475837 - Question 1

public class WalletTest {
        public static void main(String[] args) {
        MoMoWallet wallet1 = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet wallet2 = new MoMoWallet("Kwame Boateng", "0209876543", "5678");

        System.out.println("Valid deposit of 6000: " + wallet1.deposit(6000));
        System.out.println("Invalid deposit of -50: " + wallet1.deposit(-50));

        System.out.println("Withdraw 100 with wrong PIN: " + wallet1.withdraw(100, "0000"));
        System.out.println("Withdraw 1000 with correct PIN: " + wallet1.withdraw(1000, "1234"));

        System.out.println("Transfer 500 to wallet2: " + wallet1.transfer(wallet2, 500, "1234"));

        System.out.println("Withdraw 10000 (more than balance): " + wallet1.withdraw(10000, "1234"));
        System.out.println("Withdraw 4000 (breaks daily limit): " + wallet1.withdraw(4000, "1234"));

        System.out.println("Change PIN 1234 -> 4321: " + wallet1.changePin("1234", "4321"));

        try {
            MoMoWallet bad = new MoMoWallet("Bad Wallet", "123456", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }

        System.out.println(wallet1);
        System.out.println(wallet2);
    }
}