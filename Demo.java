/*Develop a Java program to create an abstract class named
Shape that contains two integers and an empty method
named printArea(). Provide three classes named Rectangle,
Triangle and Circle such that each one of the classes
extends the class Shape. Each one of the classes contain
only the method */
abstract class Shape {

    int x, y;

    abstract void printArea();
}

class Rectangle extends Shape {

    Rectangle(int l, int b) {
        x = l;
        y = b;
    }

    void printArea() {
        System.out.println("Area of Rectangle = " + (x * y));
    }
}

class Triangle extends Shape {

    Triangle(int b, int h) {
        x = b;
        y = h;
    }

    void printArea() {
        System.out.println("Area of Triangle = " + (0.5 * x * y));
    }
}

class Circle extends Shape {

    Circle(int r) {
        x = r;
    }

    void printArea() {
        System.out.println("Area of Circle = " + (3.14 * x * x));
    }
}

public class Demo {

    public static void main(String[] args) {
        Shape s;

        s = new Rectangle(4, 6);
        s.printArea();

        s = new Triangle(8, 10);
        s.printArea();

        s = new Circle(7);
        s.printArea();
    }
}
