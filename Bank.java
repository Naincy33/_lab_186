/*Develop a Java program to create a class Bank that
maintains two kinds of account for its customers, one called
savings account and the other current account. The savings
account provides compound interest and withdrawal
facilities but no cheque book facility. The current account
provides cheque book facility but no interest. Current
account holders should also maintain a minimum balance
and if the balance falls below this level, a service charge is
imposed.
Create a class Account that stores customer name, account
number and type of account. From this derive the classes
Cur-acct and Sav-acct to make them more specific to their
requirements. Include the necessary methods in order to
achieve the following tasks:
a) Accept deposit from customer and update the
balance.
b) Display the balance.
c) Compute and deposit interest
d) Permit withdrawal and update the balance
Check for the minimum balance, impose penalty if
necessary and update the balance.
*/

abstract class Account {
    protected String customerName;
    protected int accno;
    protected double balance;

    public Account(String customerName, int accno, double balance) {
        this.customerName = customerName;
        this.accno = accno;
        this.balance = balance;
    }

    public abstract void displayAccountDetails();

    public abstract void withdraw(double amount);
}

class SavingAccount extends Account {
    private double interestRate = 0.5;

    SavingAccount(String customerName, int accno, double balance) {
        super(customerName, accno, balance);
    }

    public void computeCompoundInterest(int years) {
        double amount = balance * Math.pow((1 + interestRate), years);
        double interest = amount - balance;
        balance = amount;
        System.out.println("Interest added: " + interest);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal successful. New balance: " + balance);
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    @Override
    public void displayAccountDetails() {
        System.out.println("Savings Account - " + customerName + " | Acc No: " + accno + " | Balance: " + balance);
    }
}

class CurrentAccount extends Account {
    private final double minimumBalance = 1000.0;
    private final double serviceCharge = 100.0;

    CurrentAccount(String customerName, int accno, double balance) {
        super(customerName, accno, balance);
    }

    public void issueChequeBook() {
        System.out.println("Cheque book issued to " + customerName);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            if (balance < minimumBalance) {
                balance -= serviceCharge;
                System.out.println("Balance below minimum. Service charge of " + serviceCharge + " imposed.");
            }
            System.out.println("Withdrawal successful. New balance: " + balance);
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    @Override
    public void displayAccountDetails() {
        System.out.println("Current Account - " + customerName + " | Acc No: " + accno + " | Balance: " + balance);
    }
}

public class Bank {
    public static void main(String[] args) {
        SavingAccount sa = new SavingAccount("Alice", 1001, 5000);
        sa.displayAccountDetails();
        sa.computeCompoundInterest(2);
        sa.withdraw(1000);
        sa.displayAccountDetails();

        CurrentAccount ca = new CurrentAccount("BOB", 2001, 1500);
        ca.displayAccountDetails();
        ca.issueChequeBook();
        ca.withdraw(500);
        ca.displayAccountDetails();
    }
}