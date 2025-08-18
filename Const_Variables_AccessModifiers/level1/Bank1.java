class BankAccount {
    public int accountNumber;
    protected String accountHolder;
    private double balance;

    BankAccount(int accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public double getBalance() { return balance; }
    public void deposit(double amt) { balance += amt; }
    public void withdraw(double amt) { if(balance >= amt) balance -= amt; }
}

class SavingsAccount extends BankAccount {
    double interestRate;
    SavingsAccount(int accNo, String holder, double bal, double rate) {
        super(accNo, holder, bal);
        this.interestRate = rate;
    }
    void display() {
        System.out.println(accountNumber + " | " + accountHolder + " | " + getBalance() + " | " + interestRate + "%");
    }
}

public class Bank1 {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount(101, "Aman", 5000);
        acc.deposit(2000);
        System.out.println(acc.getBalance());

        SavingsAccount sa = new SavingsAccount(102, "Raj", 10000, 5.5);
        sa.display();
    }
}
