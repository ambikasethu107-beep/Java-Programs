import java.util.Scanner;
public class Main{
public static void main(String[]args){
 Scanner sc = new Scanner(System.in);
 float A,CI;
 // System.out.print("Enter a CI:");
 //int a=sc.nextInt();

System.out.print("Enter a principal:");
 int p=sc.nextInt();
 System.out.print("Enter a percentage:");
 int r=sc.nextInt();
 System.out.print("Enter a year:");
 int n=sc.nextInt();
 A = (float) (p * Math.pow (1+(r/100.0),n));
 CI=A-p;
 System.out.print("Amount:"+A);
 System.out.print("Compound Interest:"+CI);
 }
 

 
    }

