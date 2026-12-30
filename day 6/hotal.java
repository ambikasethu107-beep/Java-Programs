
import java.util.Scanner;

class Booking {

    private String customerName;
    private String roomType;
    private int numberOfDays;
    private double pricePerDay;

    static int totalBooking = 0; 
    Booking() {
        customerName = "";
        roomType = "";
        numberOfDays = 0;
        pricePerDay = 0;
        totalBooking++;
    }
    Booking(String customerName, String roomType,
            int numberOfDays, double pricePerDay) {

        this.customerName = customerName;
        this.roomType = roomType;
        this.numberOfDays = numberOfDays;
        this.pricePerDay = pricePerDay;

        totalBooking++;
    }

    // Calculate Bill
    double calculateBill() {
        return numberOfDays * pricePerDay;
    }

    // Display Booking Details
    void display() {

        System.out.println("\n===== BOOKING DETAILS =====");

        System.out.println("Customer Name: " + customerName);
        System.out.println("Room Type: " + roomType);
        System.out.println("Number of Days: " + numberOfDays);
        System.out.println("Price Per Day: " + pricePerDay);
        System.out.println("Total Bill: " + calculateBill());
    }

    // Display Total Bookings
    static void showTotalBooking() {
        System.out.println("Total Bookings: " + totalBooking);
    }
}
public class HotelApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Room Type: ");
        String room = sc.nextLine();

        System.out.print("Enter Number of Days: ");
        int days = sc.nextInt();

        System.out.print("Enter Price Per Day: ");
        double price = sc.nextDouble();

        Booking b1 = new Booking(name, room, days, price);

        b1.display();

        Booking.showTotalBooking();

        sc.close();
    }
}
