
import java.util.Scanner;

public class DigitalWallet {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int deposit = 0;
        int withdrawal = 0;

        for (int i = 0; i < n; i++) {
            int amount = sc.nextInt();

            if (amount > 0) {
                deposit += amount;
            }
            else {
                withdrawal += -amount;
            }
        }

        int net = deposit - withdrawal;

        System.out.println("Total Deposits: " + deposit);
        System.out.println("Total Withdrawals: " + withdrawal);
        System.out.println("Net Amount: " + net);
    }
}
