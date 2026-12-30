import java.util.Scanner;

public class WarehouseBoxes {
    public static int countBoxes(int n) {
        if (n <= 0) return 0;
        return n + countBoxes(n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("Total Boxes: " + countBoxes(n));
    }
}