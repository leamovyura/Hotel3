package hotel;

public class Main {
    public static void main(String[] args) {

        Person.showPersonRules();
        Booking.showBookingRules();

        Guest guest = ObjectFactory.createGuest("Іван Петренко", "+380501234567", "AB123456", "ivan@example.com");
        Room room = ObjectFactory.createRoom(101, "Люкс", "Premium", 1500.0);
        Booking booking = ObjectFactory.createBooking("2023-11-01", "2023-11-05", guest.name, 101, "Очікує підтвердження");

        MealService meal = new MealService();
        meal.setMealServiceData("Сніданок", 200, "Континентальний");
        meal.useService();
        Service.incrementServiceCount();

        CashPayment cash = new CashPayment();
        cash.setCashPaymentData("2023-11-01", 4500, guest.name, "Марина");
        cash.processPayment();
        Payment.incrementPaymentCount();

        DataStorage.showAllData();

        Room.showTotalRooms();
        System.out.println("[Service] Кількість послуг: " + Service.totalServices);
        System.out.println("[Payment] Кількість оплат: " + Payment.totalPayments);
    }
}