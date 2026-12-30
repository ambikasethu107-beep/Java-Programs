import java.util.Scanner;

public class AtmWithdrawal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double balance = sc.nextDouble();
        double withdraw = sc.nextDouble();

        if (withdraw <= 0) {
            System.out.println("Invalid amount");
        } else if (withdraw % 100 != 0) {
            System.out.println("Amount must be divisible by 100");
        } else if (withdraw > balance) {
            System.out.println("Insufficient Balance");
        } else {
            balance -= withdraw;
            System.out.println("Withdrawal Successful");
            System.out.printf("Remaining Balance: %.0f%n", balance);
        }
    }
}