/*Program-1
A railway reservation system needs to handle multiple users booking tickets at the same time. Each booking request must be processed independently so that the system remains fast and responsive.
Write a Java program using multithreading where each user’s ticket booking is handled by a separate thread. Demonstrate how multiple threads run simultaneously to process bookings.
(try implementing in both ways ...using threads and runnable in 2 different programs) */

class TicketBooking extends Thread {

    private String passengerName;

    public TicketBooking(String passengerName) {
        this.passengerName = passengerName;
    }

    @Override
    public void run() {
        System.out.println("Booking started for: " + passengerName);
        try {
            Thread.sleep(1000);

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Booking confirmed for: " + passengerName);
    }
}

public class RailwayReservation{
    public static void main(String[] args) {
        TicketBooking user1= new TicketBooking("Naincy");
        TicketBooking user2= new TicketBooking("Mimansa");

        user1.start();
        user2.start();
    }
}