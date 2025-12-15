/*Program-3---An e-commerce app applies discounts differently:
gives 20% off 
gives 10% off
gives 50% off
All discounts implement:
interface Discount {
double apply(double price);
}
Implement the interface for all discount types.
Apply different discounts to the same product and compare the final prices.
Write a method that accepts any Discount object and prints the discounted value */

interface Discount {
    double apply(double price);
}

class TwentyPercentDiscount implements Discount {
    public double apply(double price){
        return price * 0.8;
    }
}

class TenPercentDiscount implements Discount {
    public double apply(double price){
        return price * 0.9;
    }
}

class HalfPercentDiscount implements Discount {
    public double apply(double price){
        return price * 0.5;
    }
}

public class Main1 {
    public static void main(String[] args) {
        double originalPrice = 200.0;

        Discount d20 = new TwentyPercentDiscount();
        Discount d10 = new TenPercentDiscount();
        Discount d50 = new HalfPercentDiscount();

        System.out.println("Original Price: " + originalPrice);

        System.out.print("20% off → ");
        printDiscountedPrice(originalPrice, d20);

        System.out.print("10% off → ");
        printDiscountedPrice(originalPrice, d10);

        System.out.print("50% off → ");
        printDiscountedPrice(originalPrice, d50);

        System.out.println("\nComparing final prices:");
        System.out.println("20% discount price: " + d20.apply(originalPrice));
        System.out.println("10% discount price: " + d10.apply(originalPrice));
        System.out.println("50% discount price: " + d50.apply(originalPrice));
    }

    public static void printDiscountedPrice(double price, Discount discount){
        System.out.println(discount.apply(price));
    }

}
