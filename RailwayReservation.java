import java.util.*;

class SeatAlreadyBookedException extends Exception {
    public SeatAlreadyBookedException(String message) {
        super(message);
    }
}

class Reservation {
    private final boolean[] seats;
    private final int totalSeats;

    public Reservation(int totalSeats) {
        this.totalSeats = totalSeats;
        seats = new boolean[totalSeats + 1];
    }

    public void reserveSeat(int seatNumber) throws SeatAlreadyBookedException {
        if (seatNumber < 1 || seatNumber > totalSeats) {
            throw new IllegalArgumentException(
                "Invalid seat number! Choose between 1 and " + totalSeats
            );
        }

        if (seats[seatNumber]) {
            throw new SeatAlreadyBookedException(
                "Seat " + seatNumber + " is already booked!"
            );
        }

        seats[seatNumber] = true;
        System.out.println("Success: Seat " + seatNumber + " reserved.");
    }
}

public class RailwayReservation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Reservation system = new Reservation(10);

        while (true) {
            System.out.println("\n=== RAILWAY RESERVATION SYSTEM ===");
            System.out.print("Enter seat number (1-10) or 0 to exit: ");

            try {
                int seatNumber = scanner.nextInt();
                
                // Add a way to safely exit the infinite loop
                if (seatNumber == 0) {
                    System.out.println("Exiting system. Goodbye!");
                    break; 
                }
                
                system.reserveSeat(seatNumber);
            } 
            catch (InputMismatchException e) {
                System.out.println("Error: Please enter a valid number.");
                scanner.next(); // CRITICAL: Clears the bad input from buffer
            } 
            catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } 
            catch (SeatAlreadyBookedException e) {
                System.out.println("Error: " + e.getMessage());
            } 
            finally {
                System.out.println("Reservation process is completed");
                
            }
        }
        
        scanner.close();
    }
}
