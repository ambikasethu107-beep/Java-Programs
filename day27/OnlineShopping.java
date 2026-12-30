import java.util.Scanner;

public class DiscountCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double amount = sc.nextDouble();
        boolean isPremium = sc.nextBoolean();

        double discountRate;
        if (amount < 1000) discountRate = 0.0;
        else if (amount <= 4999) discountRate = 0.10;
        else if (amount <= 9999) discountRate = 0.20;
        else discountRate = 0.30;

        double afterDiscount = amount - (amount * discountRate);
        double finalAmount = isPremium ? afterDiscount * 0.95 : afterDiscount;

        System.out.printf("Purchase Amount: %.0f%n", amount);
        System.out.printf("Discount: %.0f%%%n", discountRate * 100);
        System.out.printf("Final Amount: %.0f%n", finalAmount);
    }
}