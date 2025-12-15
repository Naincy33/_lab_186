
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class HallTicketDownloader {

    public static boolean isValidUSN(String usn) {
        return usn != null && usn.matches("USN\\d{3,}");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your USN: ");
        String usn = sc.nextLine();

        try {

            if (!isValidUSN(usn)) {
                throw new IllegalArgumentException("Invalid USN entered. Please try again.");
            }

            String fileName = usn + "_HallTicket.txt";
            File hallTicket = new File(fileName);

            Scanner fileScanner = new Scanner(hallTicket);
            System.out.println("Hall Ticket Content:");
            while (fileScanner.hasNextLine()) {
                System.out.println(fileScanner.nextLine());
            }
            fileScanner.close();

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (FileNotFoundException e) {
            System.out.println("Error: Hall ticket file not found for USN " + usn);
        } finally {
            System.out.println("Process completed. Thank you for using the Hall Ticket Downloader.");
            sc.close();
        }
    }
}
