import java.util.Scanner;

abstract class Vehicle {
    protected String vehicleNumber;
    protected double rentalPricePerDay;

    public Vehicle(String vehicleNumber, double rentalPricePerDay) {
        this.vehicleNumber = vehicleNumber;
        this.rentalPricePerDay = rentalPricePerDay;
    }

    public abstract double calculateRent(int days);
}

class Car extends Vehicle {
    public Car(String vehicleNumber, double rentalPricePerDay) {
        super(vehicleNumber, rentalPricePerDay);
    }

    @Override
    public double calculateRent(int days) {
        return (rentalPricePerDay * days) * 1.10; // 10% service charge
    }
}

class Bike extends Vehicle {
    public Bike(String vehicleNumber, double rentalPricePerDay) {
        super(vehicleNumber, rentalPricePerDay);
    }

    @Override
    public double calculateRent(int days) {
        return (rentalPricePerDay * days) * 1.05; // 5% service charge
    }
}

public class VehicleRentalApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String type = sc.nextLine().trim();
        String number = sc.nextLine().trim();
        double price = sc.nextDouble();
        int days = sc.nextInt();

        Vehicle v = type.equalsIgnoreCase("Bike")
                ? new Bike(number, price)
                : new Car(number, price);

        System.out.println("Vehicle Type: " + type);
        System.out.printf("Total Rent: %.2f%n", v.calculateRent(days));
    }
}