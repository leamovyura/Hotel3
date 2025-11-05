package hotel;

import java.util.ArrayList;

public class DataStorage {
    public static ArrayList<Guest> guests = new ArrayList<>();
    public static ArrayList<Room> rooms = new ArrayList<>();
    public static ArrayList<Booking> bookings = new ArrayList<>();

    public static void addGuest(Guest g) {
        guests.add(g);
    }

    public static void addRoom(Room r) {
        rooms.add(r);
    }

    public static void addBooking(Booking b) {
        bookings.add(b);
    }

    public static void showAllData() {
        System.out.println("\n===== Дані у системі =====");
        System.out.println("Гості:");
        for (Guest g : guests) g.showInfo();

        System.out.println("\nКімнати:");
        for (Room r : rooms) r.showRoomInfo();

        System.out.println("\nБронювання:");
        for (Booking b : bookings) System.out.println(b);
    }
}
