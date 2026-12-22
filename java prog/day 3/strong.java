import java.util.Scanner;
public class CheckStrong{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number:");
        int num=sc.nextInt();
        int temp =num;
        int sum =0;
        while(num>0){
            int rem =num % 10;
            int fact=1;
            for(int i=1; i<=rem; i++){
                fact=fact*i;
            }
            sum=sum+fact;
            num=num/10;
        }
        if (sum==temp){
            System.out.println("It is a strong no");
        }
        else{
            System.out.println("It is a not strong no");
        }
    }
}