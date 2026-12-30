import java.util.Scanner;

abstract class Payment {
    public abstract void processPayment(double amount);
}

class UpiPayment extends Payment {
    @Override
    public void processPayment(double amount) {
        double charge = amount * 0.01;
        System.out.println("Payment Method: UPI");
        System.out.printf("Transaction Amount: %.2f%n", amount);
        System.out.printf("Additional Charge: %.2f%n", charge);
        System.out.printf("Final Amount: %.2f%n", amount + charge);
    }
}

class CardPayment extends Payment {
    @Override
    public void processPayment(double amount) {
        double charge = amount * 0.02;
        System.out.println("Payment Method: CARD");
        System.out.printf("Transaction Amount: %.2f%n", amount);
        System.out.printf("Additional Charge: %.2f%n", charge);
        System.out.printf("Final Amount: %.2f%n", amount + charge);
    }
}

public class PaymentGatewayApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String method = sc.next().trim();
        double amount = sc.nextDouble();

        Payment payment = method.equalsIgnoreCase("CARD")
                ? new CardPayment()
                : new UpiPayment();
        payment.processPayment(amount);
    }
}