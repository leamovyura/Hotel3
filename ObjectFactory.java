package hotel;

public class ObjectFactory {
    public static Guest createGuest(String n, String ph, String pid, String em) {
        Guest g = new Guest();
        g.setGuestData(n, ph, pid, em);
        DataStorage.addGuest(g);
        return g;
    }

    public static Room createRoom(int num, String type, String cat, double price) {
        Room r = new Room();
        r.setRoomData(num, type, cat, price);
        Room.incrementRoomCount();
        DataStorage.addRoom(r);
        return r;
    }

    public static Booking createBooking(String sd, String ed, String gName, int rNum, String st) {
        Booking b = new Booking();
        b.setBookingData(sd, ed, gName, rNum, st);
        DataStorage.addBooking(b);
        return b;
    }
}
