public class User{
    private String userId;
    private double balance;

    public User(String userId, double balance) {
        this.userId = userId;
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public String getUserId() {
        return userId;
    }

    public synchronized void credit(double amount) {
        this.balance += amount;
    }

    public synchronized void debit(double amount) {
        if(this.balance < amount) {
            throw new IllegalArgumentException("Insufficient balance");
        }
        this.balance -= amount;
    }
}