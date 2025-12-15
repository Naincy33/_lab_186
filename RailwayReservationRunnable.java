// RailwayReservationRunnable.java

class BookingRunnable implements Runnable {

    private String userName;

    public BookingRunnable(String userName) {
        this.userName = userName;
    }

    @Override
    public void run() {
        System.out.println("Booking started for user: " + userName);
        try {

            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Booking confirmed for user: " + userName);
    }
}

public class RailwayReservationRunnable {

    public static void main(String[] args) {
        Thread user1 = new Thread(new BookingRunnable("Naincy"));
        Thread user2 = new Thread(new BookingRunnable("Mimansa"));
        Thread user3 = new Thread(new BookingRunnable("Nisha"));

        user1.start();
        user2.start();
        user3.start();
    }
}
