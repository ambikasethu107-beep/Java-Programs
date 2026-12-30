import java.util.Scanner;
public class CheckPrime{
    public static void main(String[]args){
        int num,cout=0;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a Number:");
        num=sc.nextInt();
        for(int i=1;i<=num;i++){
            if(num%i==0){
                cout ++;
            }
        }
        if(cout==2){
            System.out.println(num+"is a prime number");
        }
        else{
            System.out.println(num+"is not a prime number");

        }
        sc.close();
    }
}