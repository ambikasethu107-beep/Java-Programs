import java.util.Scanner;

public class ElectricityBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine().trim();
        int units = sc.nextInt();

        double bill = 50.0; // Fixed charge
        int remaining = units;

        int u1 = Math.min(remaining, 100);
        bill += u1 * 2.0;
        remaining -= u1;

        if (remaining > 0) {
            int u2 = Math.min(remaining, 100);
            bill += u2 * 3.0;
            remaining -= u2;
        }
        if (remaining > 0) {
            bill += remaining * 5.0;
        }

        System.out.println("Customer Name: " + name);
        System.out.println("Units Consumed: " + units);
        System.out.println("Total Bill: " + (bill % 1 == 0 ? (long) bill : bill));
    }
}