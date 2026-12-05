class BankAccount {
    private double balance;

    public void deposit(double amount) {
        if (amount > 0)
            balance += amount;
    }

    public double getBalance() {
        return balance;
    }
}

public class Q21_Encapsulation {
    public static void main(String[] args) {
        BankAccount a = new BankAccount();
        a.deposit(1500);
        System.out.println("Balance: " + a.getBalance());
    }
}
