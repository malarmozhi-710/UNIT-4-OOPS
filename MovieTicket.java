import java.util.*;

class MovieNotAvailableException extends Exception {
    public MovieNotAvailableException(String message) {
        super(message);
    }
}
class SeatNotAvailableException extends Exception {
    public SeatNotAvailableException(String message) {
        super(message);
    }
}
class Customer {
    String name;

    Customer(String name) {
        this.name = name;
    }
}
class Show {
    String movieName;
    int availableSeats;

    Show(String movieName, int seats) {
        this.movieName = movieName;
        this.availableSeats = seats;
    }

    void checkMovie(String movie) throws MovieNotAvailableException {
        if (!movie.equalsIgnoreCase(movieName)) {
            throw new MovieNotAvailableException("Movie not available");
        }
    }

    void bookSeat(int seats) throws SeatNotAvailableException {
        if (seats > availableSeats) {
            throw new SeatNotAvailableException("Seats not available");
        }
        availableSeats -= seats;
    }
}

// Main Class
public class MovieTicket {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Show show = new Show("Leo", 10);

        try {

            System.out.println("Enter Customer Name:");
            String cname = sc.nextLine();
            Customer c = new Customer(cname);

            System.out.println("Enter Movie Name:");
            String movie = sc.nextLine();

            show.checkMovie(movie);

            System.out.println("Enter number of seats:");
            int seats = sc.nextInt();

            show.bookSeat(seats);

            System.out.println("Booking Successful!");
            System.out.println("Customer: " + c.name);
            System.out.println("Movie: " + show.movieName);
            System.out.println("Seats Booked: " + seats);
            System.out.println("Seats Remaining: " + show.availableSeats);

        }

        catch (MovieNotAvailableException e) {
            System.out.println("Exception: " + e.getMessage());
        }

        catch (SeatNotAvailableException e) {
            System.out.println("Exception: " + e.getMessage());
        }

        sc.close();
    }
}