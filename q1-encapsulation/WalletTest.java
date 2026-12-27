// YajageeNakoja Samuel-22483609- question.1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        System.out.println("Wallet created");

        System.out.println("Deposit 500: " + ama.deposit(500));
        System.out.println("Deposit -20: " + ama.deposit(-20));
        System.out.println("Balance: " + ama.getBalance());

        try {
            MoMoWallet bad = new MoMoWallet("Kofi", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}