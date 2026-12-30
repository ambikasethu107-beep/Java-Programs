import java.util.Scanner;

public class LoanPayment {
    public static long calculateTotalPayment(long monthlyPayment, int months) {
        if (months <= 0) return 0;
        return monthlyPayment + calculateTotalPayment(monthlyPayment, months - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long payment = sc.nextLong();
        int months = sc.nextInt();
        System.out.println("Total Payment: " + calculateTotalPayment(payment, months));
    }
}