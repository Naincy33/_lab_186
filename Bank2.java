abstract class Account {
    protected String customerName;
    protected int accNo;
    protected String accType;
    protected double balance;

    Account(String customerName, int accNo, String accType, double balance) {
        this.customerName = customerName;
        this.accNo = accNo;
        this.accType = accType;
        this.balance = balance;
    }

    // a) Deposit
    void deposit(double amount) {
        balance += amount;
        System.out.println("Amount deposited: " + amount);
    }

    // b) Display balance
    void displayBalance() {
        System.out.println("Balance = " + balance);
    }

    // d) Withdraw (abstract)
    abstract void withdraw(double amount);
}
class SavAcct extends Account {
    private double rate = 0.05;   // 5% interest

    SavAcct(String name, int accNo, double balance) {
        super(name, accNo, "Savings", balance);
    }

    // c) Compute and deposit interest
    void computeInterest() {
        double interest = balance * rate;
        balance += interest;
        System.out.println("Interest added: " + interest);
    }

    @Override
    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal successful");
        } else {
            System.out.println("Insufficient balance");
        }
    }
}
class CurAcct extends Account {
    private final double minBalance = 1000;
    private final double penalty = 100;

    CurAcct(String name, int accNo, double balance) {
        super(name, accNo, "Current", balance);
    }

    @Override
    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;

            if (balance < minBalance) {
                balance -= penalty;
                System.out.println("Minimum balance not maintained. Penalty imposed: " + penalty);
            }
        } else {
            System.out.println("Insufficient balance");
        }
    }

    void chequeBookFacility() {
        System.out.println("Cheque book facility available");
    }
}
public class Bank2 {
    public static void main(String[] args) {

        // Savings Account
        Account a1 = new SavAcct("Alice", 101, 5000);
        a1.displayBalance();
        a1.deposit(2000);
        ((SavAcct) a1).computeInterest();
        a1.withdraw(1500);
        a1.displayBalance();

        System.out.println();

        // Current Account
        Account a2 = new CurAcct("Bob", 201, 1500);
        a2.displayBalance();
        a2.deposit(500);
        ((CurAcct) a2).chequeBookFacility();
        a2.withdraw(1200);
        a2.displayBalance();
    }
}
