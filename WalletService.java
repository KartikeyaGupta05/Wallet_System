import java.util.concurrent.ConcurrentHashMap;

public class WalletService {
    ConcurrentHashMap<String, User> users;

    public WalletService() {
        this.users = new ConcurrentHashMap<>();
    }

    public void createUser(String userId, double initialBalance) {
        users.putIfAbsent(userId, new User(userId, initialBalance));
    }

    public double getBalance(String userId) {
        User user = users.get(userId);
        if(user == null) {
            throw new IllegalArgumentException("User not found");
        }
        return user.getBalance();
    }

    public void credit(String userId, double amount) {
        User user = users.get(userId);
        if(user == null) {
            throw new IllegalArgumentException("User not found");
        }
        user.credit(amount);
    }

    public void debit(String userId, double amount) {
        User user = users.get(userId);
        if(user == null) {
            throw new IllegalArgumentException("User not found");
        }
        user.debit(amount);
    }
}
