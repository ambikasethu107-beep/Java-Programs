
import java.util.*;

public class GroceryCart {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        ArrayList<Integer> prices = new ArrayList<>();

        int total = 0;
        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            int price = sc.nextInt();

            prices.add(price);

            total += price;

            if (price > highest) {
                highest = price;
            }

            if (price < lowest) {
                lowest = price;
            }
        }

        System.out.println("Product Prices: " + prices);
        System.out.println("Total Price: " + total);
        System.out.println("Highest Price: " + highest);
        System.out.println("Lowest Price: " + lowest);
    }
}
