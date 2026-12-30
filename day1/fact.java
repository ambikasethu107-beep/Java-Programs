import java.util.Scanner;
public class Factorial{
    public static void main(String[]args){
        System.out.println("Enter the Number:");
        Scanner sc=new Scanner(System.in);
        int a = sc.nextInt();
        System.out.println("factorial of "+a+" is :"+factorial(a));
        sc.close();
    }
    public static int factorial(int n){
        if(n==0 || n==1){
            return 1;
        }
        return n*factorial(n-1);
    }
}