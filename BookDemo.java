import java.util.*;

class Book {
    private String name;
    private String author;
    private double price;
    private int num_pages;

    public Book(String name, String author, double price, int num_pages) {
        this.name = name;
        this.author = author;
        this.price = price;
        this.num_pages = num_pages;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setNum_pages(int num_pages) {
        this.num_pages = num_pages;
    }

    public String getName() {
        return name;
    }

    public String getAuthor() {
        return author;
    }

    public double getPrice() {
        return price;
    }

    public int getNum_pages() {
        return num_pages;
    }

    public String toString() {
        return "Book Name: " + name +
                "\nAuthor: " + author +
                "\nPrice: Rs." + price +
                "\nNumber of Pages: " + num_pages + "\n";
    }
}

public class BookDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of books : ");
        int n = sc.nextInt();
       // sc.nextLine();

        Book books[] = new Book[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Enter details for book "+ (i + 1) +" : ");
            System.out.print(" Enter Book name : ");
            String name = sc.next();
            System.out.print(" Enter author name : ");
            String author = sc.next();
            System.out.print(" Enter price of book : ");
            double price = sc.nextDouble();
            System.out.print(" Enter number of pages : ");
            int num_pages = sc.nextInt();
            //sc.nextLine();

            books[i] = new Book(name, author, price, num_pages);
        }

        System.out.println("\n   Book Details   ");
        for (int i = 0; i < n; i++) {
            System.out.println("Book " + (i + 1) + " Details:");
            System.out.println(books[i].toString());
        }

        sc.close();
    }
}
