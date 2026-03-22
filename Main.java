import java.lang.Thread;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        WalletService wallet = new WalletService();

        wallet.createUser("user1", 100.0);

        Thread t1 = new Thread(() -> {
            try {
                wallet.debit("user1", 50.0);
                System.out.println("Thread 1: Debited 50.0");
            } catch (Exception e) {
                System.out.println("Thread 1: Failed to debit: " + e.getMessage());
            }
        });

        Thread t2 = new Thread(() -> {
            try {
                wallet.debit("user1", 70.0);
                System.out.println("Thread 2: Debited 70.0");
            } catch (Exception e) {
                System.out.println("Thread 2: Failed to debit: " + e.getMessage());
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final balance for user1: " + wallet.getBalance("user1"));
    }
}
