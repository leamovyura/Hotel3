package hotel;

public class Room {
    protected int number;
    protected String type;
    protected String category;
    protected double price;

    public void setRoomData(int num, String t, String cat, double pr) {
        number = num;
        type = t;
        category = cat;
        price = pr;
    }

    public void showRoomInfo() {
        System.out.println("Кімната №" + number + " (" + type + ", " + category + "), Ціна: " + price + " грн");
    }

    public static int totalRooms = 0;

    public static void incrementRoomCount() {
        totalRooms++;
    }

    public static void showTotalRooms() {
        System.out.println("[Room] Загальна кількість створених кімнат: " + totalRooms);
    }
}
