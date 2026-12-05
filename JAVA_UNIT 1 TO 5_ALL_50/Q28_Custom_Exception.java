class LowBalanceException extends Exception {
    LowBalanceException(String msg) {
        super(msg);
    }
}

public class Q28_Custom_Exception {
    static void withdraw(int balance, int amount) throws LowBalanceException {
        if (amount > balance)
            throw new LowBalanceException("Insufficient balance");
        System.out.println("Withdrawal successful");
    }

    public static void main(String[] args) {
        try {
            withdraw(500, 700);
        } catch (LowBalanceException e) {
            System.out.println(e.getMessage());
        }
    }
}
