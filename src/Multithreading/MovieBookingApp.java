package Multithreading;

// Class to manage seat bookings
class BookTheaterApp {
    private static int total_seats = 20;

    // Synchronized method to book seats
    public static synchronized void bookSeat(int seats) {
        if (total_seats >= seats) {
            System.out.println(seats + " seats booked successfully");
            total_seats -= seats;
            System.out.println("Seats left: " + total_seats);
        } else {
            System.out.println("Seats cannot be booked");
            System.out.println("Seats left: " + total_seats);
        }
    }
}

// Thread class to book seats
class BookingThread extends Thread {
    private final BookTheaterApp theaterApp;
    private final int seats;

    public BookingThread(BookTheaterApp theaterApp, int seats) {
        this.theaterApp = theaterApp;
        this.seats = seats;
    }

    @Override
    public void run() {
        theaterApp.bookSeat(seats);
    }
}

// Main class to run the application
public class MovieBookingApp {
    public static void main(String[] args) {
        BookTheaterApp theaterApp = new BookTheaterApp();

        // Create and start threads to book seats
        BookingThread t1 = new BookingThread(theaterApp, 7);
        BookingThread t2 = new BookingThread(theaterApp, 6);
        BookingThread t3 = new BookingThread(theaterApp, 7);
        BookingThread t4 = new BookingThread(theaterApp, 9);

        t1.start();
        t2.start();
        t3.start();
        t4.start();
    }
}
