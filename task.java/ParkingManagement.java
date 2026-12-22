
import java.util.Scanner;

class Customer {

    private String name;
    private String vehicleNumber;
    private String vehicleType;
    private int duration;

    public void setDetails(String name, String vehicleNumber,
                           String vehicleType, int duration) {
        this.name = name;
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.duration = duration;
    }

    public String getName() {
        return name;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public int getDuration() {
        return duration;
    }
}

public class ParkingManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        boolean[] slots = new boolean[10];

        // Initially all slots are occupied
        for (int i = 0; i < 10; i++) {
            slots[i] = true;
        }

        // Slot 7 and 8 are available
        slots[6] = false;
        slots[7] = false;

        System.out.println("===== PARKING MANAGEMENT SYSTEM =====");

        System.out.println("\nAvailable Parking Slots:");

        for (int i = 0; i < 10; i++) {
            if (!slots[i]) {
                System.out.println("Slot " + (i + 1) + " - Available");
            }
        }

        System.out.print("\nEnter Parking Slot Number: ");
        int slot = sc.nextInt();

        if (slot < 1 || slot > 10) {
            System.out.println("Invalid Parking Slot!");
            sc.close();
            return;
        }

        if (slots[slot - 1]) {
            System.out.println("Slot Unavailable!");
            System.out.println("Vehicle Not Occupied!");
            sc.close();
            return;
        }

        System.out.println("Slot Available!");

        sc.nextLine();

        Customer c = new Customer();

        System.out.print("\nEnter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Vehicle Number: ");
        String number = sc.nextLine();

        System.out.println("\n1. Bike");
        System.out.println("2. Car");

        System.out.print("Choose Vehicle Type: ");
        int choice = sc.nextInt();

        String type;

        switch (choice) {

            case 1:
                type = "Bike";
                break;

            case 2:
                type = "Car";
                break;

            default:
                System.out.println("Invalid Vehicle Type!");
                sc.close();
                return;
        }

        System.out.print("\nEnter Parking Duration (Hours): ");
        int hours = sc.nextInt();

        if (hours <= 0) {
            System.out.println("Invalid Duration!");
            sc.close();
            return;
        }

        double charge = hours * 55.0;

        c.setDetails(name, number, type, hours);

        slots[slot - 1] = true;

        System.out.println("\n===== CUSTOMER PARKING DETAILS =====");

        System.out.println("Customer Name: " + c.getName());
        System.out.println("Vehicle Number: " + c.getVehicleNumber());
        System.out.println("Vehicle Type: " + c.getVehicleType());
        System.out.println("Parking Slot: " + slot);
        System.out.println("Duration: " + c.getDuration() + " Hours");
        System.out.println("Parking Charge: Rs." + charge);

        System.out.println("\nVehicle Occupied Successfully!");

        sc.close();
    }
}
