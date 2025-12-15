/*.Program-2--Your app supports multiple payment options:and .
Each payment method must implement:
interface Payment {
boolean process(double amount);
}
Implement classes for each payment type.
For CreditCard, reject payments above ₹50,000.
For UPI, accept only if amount ≤ ₹1,00,000.
Test all payment methods in main().*/

interface Payment {
    boolean process(double amount);
}

class CreditCard implements Payment {
    public boolean process(double amount) {
        if (amount > 50000) {
            System.out.println("CreditCard: Payment of Rs." + amount + " rejected (limit Rs.50,000).");
            return false;
        } else {
            System.out.println("CreditCard: Payment of Rs." + amount + " processed successfully.");
            return true;
        }
    }
}

class UPI implements Payment {
    public boolean process(double amount) {
        if (amount < 100000) {
            System.out.println("UPI: Payment of Rs." + amount + "processed successfully.");
            return true;
        } else {
            System.out.println("UPI: Payment of Rs." + amount + " rejected (limit Rs. 1,00,000).");
            return false;
        }
    }
}

public class PaymentTest {
    public static void main(String[] args) {
        Payment[] payments = {
                new CreditCard(),
                new UPI(),
        };
        double[] testAmounts = { 30000, 75000, 120000 };
        for (Payment payment : payments) {
            for (double amount : testAmounts) {
                System.out.println("-----------------");
                payment.process(amount);

            }
        }
    }
}                         