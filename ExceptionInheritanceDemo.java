
import java.util.Scanner;

class WrongAge extends Exception {

    public WrongAge(String msg) {
        super(msg);
    }
}

class Father {

    protected int fatherAge;

    Father(int age) throws WrongAge {
        if (age < 0) {
            throw new WrongAge("Father's age cannot be negative");
        }
        fatherAge = age;
    }
}

class Son extends Father {

    private int sonAge;

    Son(int fatherAge, int sonAge) throws WrongAge {
        super(fatherAge);

        if (sonAge >= fatherAge) {
            throw new WrongAge("Son's age must be less than Father's age");
        }

        this.sonAge = sonAge;

        System.out.println("Father's Age: " + fatherAge);
        System.out.println("Son's Age: " + sonAge);
    }
}

public class ExceptionInheritanceDemo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter Father's Age: ");
            int fAge = sc.nextInt();

            System.out.print("Enter Son's Age: ");
            int sAge = sc.nextInt();

            Son s = new Son(fAge, sAge);

        } catch (WrongAge e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}
