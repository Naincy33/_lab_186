class BankAccount {
String accountNumber;
String customerName;
double balance;

static int accountCount = 0;
static double interestRate;

static {
interestRate = 4.5;
System.out.println("Static block: Initial interest rate set to " + interestRate + "%;");
}

BankAccount(String accountNumber, String customerName, double initialBalance) {
this.accountNumber = accountNumber;
this.customerName = customerName;
this.balance = initialBalance;
accountCount++;
}

void deposit(double amount) {
if (amount > 0) {
balance += amount;
} else {
System.out.println("Cannot deposit non-positive amount: " + amount);
}
}

void withdraw(double amount) {
if (amount <= 0) {
System.out.println("Cannot withdraw non-positive amount: " + amount);
} else if (balance < amount) {
System.out.println("Insufficient balance. Requested: " + amount + ", Available: " + balance);
} else {
balance -= amount;
}
}

void addInterest(double years) {
if (years <= 0) {
System.out.println("No time passed, no interest added.");
return;
}
double r = interestRate / 100.0;
balance += balance * r * years;
}

static void changeInterestRate(double newRate) {
if (newRate < 0) {
System.out.println("Interest rate cannot be negative: " + newRate);
} else {
interestRate = newRate;
}
}

static int getAccountCount() {
return accountCount;

}
static double getInterestRate()
{
return interestRate;
}

void displayDetails() {
System.out.println("---");
System.out.println("Account Number: " + accountNumber);
System.out.println("Customer Name: " + customerName);
System.out.printf("Balance: $%.2f%n", balance);
System.out.println("---");
}
}

class BankStatic {
public static void main(String[] args) {
System.out.println("Creating bank accounts...");
System.out.println("---");

BankAccount acc1 = new BankAccount("ACC001", "Ram", 5000.0);
BankAccount acc2 = new BankAccount("ACC002", "Sita", 2000.0);
BankAccount acc3 = new BankAccount("ACC003", "Shyam", 1200.0);

System.out.println("Total number of accounts created: " + BankAccount.getAccountCount());
System.out.println("---");

System.out.println("Initial account details:");
acc1.displayDetails();
acc2.displayDetails();
acc3.displayDetails();

System.out.println("Adding interest based on interest rate - " + BankAccount.getInterestRate() + "%");
acc1.addInterest(1);
acc2.addInterest(1);
acc3.addInterest(1);

System.out.println("Balances after interest:");
acc1.displayDetails();
acc2.displayDetails();
acc3.displayDetails();

System.out.println("Changing interest rate to 5.5%");
BankAccount.changeInterestRate(5.5);

System.out.println("New interest rate: " + BankAccount.getInterestRate() + "%");
System.out.println("Adding interest again with new rate:");
acc1.addInterest(1);
acc2.addInterest(1);
acc3.addInterest(1);

System.out.println("Final balances:");
acc1.displayDetails();
acc2.displayDetails();
acc3.displayDetails();
}
}

    