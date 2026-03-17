
import java.io.*;
import java.util.*;

// Serializable Booking System
class BookingSystem implements Serializable {

    private static final long serialVersionUID = 1L;

    int singleRooms;
    int doubleRooms;
    Map<String, String> bookings;

    public BookingSystem() {
        singleRooms = 5;
        doubleRooms = 3;
        bookings = new HashMap<>();
    }

    // Book Room
    public void bookRoom(String id, String type) {
        if (type.equalsIgnoreCase("single") && singleRooms > 0) {
            singleRooms--;
            bookings.put(id, "single");
            System.out.println("Booked SINGLE room for ID: " + id);
        } else if (type.equalsIgnoreCase("double") && doubleRooms > 0) {
            doubleRooms--;
            bookings.put(id, "double");
            System.out.println("Booked DOUBLE room for ID: " + id);
        } else {
            System.out.println("Booking failed for ID: " + id);
        }
    }

    // Display state
    public void display() {
        System.out.println("\nCurrent State:");
        System.out.println("Single Rooms: " + singleRooms);
        System.out.println("Double Rooms: " + doubleRooms);
        System.out.println("Bookings: " + bookings);
    }
}

// Persistence Service
class PersistenceService {

    private static final String FILE_NAME = "booking_data.ser";

    // Save system state
    public static void save(BookingSystem system) {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {

            oos.writeObject(system);
            System.out.println("\nSystem state saved successfully.");

        } catch (IOException e) {
            System.out.println("Error saving system state.");
        }
    }

    // Load system state
    public static BookingSystem load() {
        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(FILE_NAME))) {

            BookingSystem system = (BookingSystem) ois.readObject();
            System.out.println("System state restored successfully.");
            return system;

        } catch (FileNotFoundException e) {
            System.out.println("No previous data found. Starting fresh.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Corrupted data. Starting with safe state.");
        }

        return new BookingSystem(); // fallback
    }
}

// Main Class
public class UseCase12DataPersistenceRecovery {

    public static void main(String[] args) {

        // Step 1: Load previous state (Recovery)
        BookingSystem system = PersistenceService.load();

        // Step 2: Perform operations
        system.bookRoom("B1", "single");
        system.bookRoom("B2", "double");

        system.display();

        // Step 3: Save state before shutdown
        PersistenceService.save(system);
    }
}