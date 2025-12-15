/*Write a program that demonstrates handling of exceptions
in inheritance tree. Create a base class called “Father” and
derived class called “Son” which extends the base class. In
Father class, implement a constructor which takes the age
and throws the exception WrongAge( ) when the input
age<0. In Son class, implement a constructor that uses both
father and son’s age and throws an exception if son’s age is
>=father’s age*/
import java.util.*;


class WrongAgeException extends Exception {
    public WrongAgeException(String message) { 
        super(message);
    }
}


class Father {
    int age;

    public Father(int age) throws WrongAgeException {
        if (age <= 0) {
            throw new WrongAgeException("Age must be greater than 0");
        }
        this.age = age;   
    }
}


class Son extends Father {
    int s_age;

    public Son(int f_age, int s_age) throws WrongAgeException {
        super(f_age);  
        if (s_age >= f_age) {
            throw new WrongAgeException("Son's age cannot be greater than or equal to father's age");
        }
        this.s_age = s_age;   
}
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Enter age of Father:");
            int f_age = sc.nextInt();

            System.out.println("Enter age of Son:");
            int s_age = sc.nextInt();

            Son s = new Son(f_age, s_age);
            System.out.println("Father's age: " + f_age);
            System.out.println("Son's age: " + s_age);

        } catch (WrongAgeException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        sc.close();
    }
}