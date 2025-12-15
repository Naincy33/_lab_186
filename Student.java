
import java.util.*;

class Student {

    String usn, name;
    int[] credits;
    int[] marks;
    int n;

    void acceptDetails(Scanner sc) {
        System.out.print("Enter USN: ");
        usn = sc.next();

        System.out.print("Enter Name: ");
        name = sc.next();

        System.out.print("Enter number of subjects: ");
        n = sc.nextInt();

        credits = new int[n];
        marks = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter credits: ");
            credits[i] = sc.nextInt();

            System.out.print("Enter marks: ");
            marks[i] = sc.nextInt();
        }
    }

    void displayDetails() {
        System.out.println("\nUSN: " + usn);
        System.out.println("Name: " + name);
        for (int i = 0; i < n; i++) {
            System.out.println("Subject " + (i + 1)
                    + " Credits: " + credits[i]
                    + " Marks: " + marks[i]);
        }
    }

    void calculateSGPA() {
        int totalCredits = 0, total = 0;

        for (int i = 0; i < n; i++) {
            int gp = gradePoint(marks[i]);
            total += gp * credits[i];
            totalCredits += credits[i];
        }

        double sgpa = (double) total / totalCredits;
        System.out.printf("SGPA = %.2f\n", + sgpa);
    }

    int gradePoint(int m) {
        if (m >= 90) {
            return 10;
        }
        if (m >= 80) {
            return 9;
        }
        if (m >= 70) {
            return 8;
        }
        if (m >= 60) {
            return 7;
        }
        if (m >= 50) {
            return 6;
        }
        if (m >= 40) {
            return 5;
        }
        return 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int count = sc.nextInt();

        Student[] s = new Student[count];

        for (int i = 0; i < count; i++) {
            System.out.println("\nEnter details of Student " + (i + 1));
            s[i] = new Student();
            s[i].acceptDetails(sc);
        }

        for (int i = 0; i < count; i++) {
            System.out.println("\nStudent " + (i + 1) + " Details");
            s[i].displayDetails();
            s[i].calculateSGPA();
        }
    }
}
