// YajageeNakoja Samuel-22483609- question.1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kojo = new MoMoWallet("Kojo Boateng", "0551234567", "5678");

        System.out.println("Deposit 500: " + ama.deposit(500));
        System.out.println("Deposit -20: " + ama.deposit(-20));
        System.out.println("Wrong PIN: " + ama.withdraw(100, "0000"));
        System.out.println("Withdraw 100: " + ama.withdraw(100, "1234"));
        System.out.println("Withdraw 1000: " + ama.withdraw(1000, "1234"));
        System.out.println("Transfer 50: " + ama.transfer(kojo, 50, "1234"));
        System.out.println("Ama: " + ama.getBalance());
        System.out.println("Kojo: " + kojo.getBalance());

        System.out.println("Change PIN: " + ama.changePin("1234", "4321"));
        System.out.println("Deposit 6000: " + ama.deposit(6000));
        System.out.println("Break daily limit: " + ama.withdraw(5000, "4321"));
        System.out.println(ama);
        System.out.println(kojo);

        try {
            MoMoWallet bad = new MoMoWallet("Kofi", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}