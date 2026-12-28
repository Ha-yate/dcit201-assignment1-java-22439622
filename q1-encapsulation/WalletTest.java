// Mohammed Mubarak Abdul-Nasir, 22439622, Question 1 - Encapsulation
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kojo = new MoMoWallet("Kojo Owusu", "0209876543", "5678");

        System.out.println("Valid deposit: " + ama.deposit(10000));
        System.out.println("Invalid deposit: " + ama.deposit(-50));
        System.out.println("Withdrawal with wrong PIN: " + ama.withdraw(100, "0000"));
        System.out.println("Successful withdrawal: " + ama.withdraw(200, "1234"));
        System.out.println("Transfer: " + ama.transfer(kojo, 100, "1234"));
        System.out.println("Withdraw more than balance: " + ama.withdraw(999999, "1234"));
        System.out.println("Withdraw over daily limit: " + ama.withdraw(4800, "1234"));
        System.out.println("Change PIN: " + ama.changePin("1234", "4321"));
        try {
            MoMoWallet bad = new MoMoWallet("Bad Guy", "123", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone number: " + e.getMessage());
        }

        System.out.println(ama);
        System.out.println(kojo);
    }
}
