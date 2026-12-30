import java.util.Scanner;

class Main {

    static int factorial(int n) {
        if (n == 0 || n == 1)
            return 1;

        return n * factorial(n - 1);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int temp = num;
        int sum = 0;
        int reverse = 0;
        int count = 0;
        int armstrong = 0;

        while (temp > 0) {

            int digit = temp % 10;

            sum = sum + digit;
            reverse = reverse * 10 + digit;
            count++;

            armstrong = armstrong + digit * digit * digit;

            temp = temp / 10;
        }

        boolean palindrome = (num == reverse);
        boolean isArmstrong = (num == armstrong);

        boolean prime = true;

        if (num <= 1) {
            prime = false;
        } else {
            for (int i = 2; i <= num / 2; i++) {
                if (num % i == 0) {
                    prime = false;
                    break;
                }
            }
        }

        System.out.println(" NUMBER ANALYSIS ");
        System.out.println("Original Number: " + num);
        System.out.println("Sum of Digits: " + sum);
        System.out.println("Reverse Number: " + reverse);
        System.out.println("Digit Count: " + count);
        System.out.println("Palindrome: " + (palindrome ? "Yes" : "No"));
        System.out.println("Armstrong: " + (isArmstrong ? "Yes" : "No"));
        System.out.println("Prime: " + (prime ? "Yes" : "No"));
        System.out.println("Factorial of Digit Sum: " + factorial(sum));

        sc.close();
    }
}