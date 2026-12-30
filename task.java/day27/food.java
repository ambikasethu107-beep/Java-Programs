import java.util.Scanner;

public class DeliveryCharges {
    public static int calculateCharges(int distance) {
        int charge = 0;
        int d1 = Math.min(distance, 3);
        charge += d1 * 20;
        int rem = distance - d1;

        if (rem > 0) {
            int d2 = Math.min(rem, 4);
            charge += d2 * 15;
            rem -= d2;
        }
        if (rem > 0) {
            charge += rem * 10;
        }
        return charge;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int distance = sc.nextInt();
        System.out.println(calculateCharges(distance));
    }
}