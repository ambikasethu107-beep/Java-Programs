import java.util.Scanner;

public class PerformanceAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int s1 = sc.nextInt();
        int s2 = sc.nextInt();
        int s3 = sc.nextInt();

        int total = s1 + s2 + s3;
        double avg = total / 3.0;

        String grade;
        if (s1 < 35 || s2 < 35 || s3 < 35) grade = "Fail";
        else if (avg >= 90) grade = "A";
        else if (avg >= 80) grade = "B";
        else if (avg >= 70) grade = "C";
        else if (avg >= 50) grade = "D";
        else grade = "Fail";

        System.out.println("Total: " + total);
        System.out.printf("Average: %.2f%n", avg);
        System.out.println("Grade: " + grade);
    }
}