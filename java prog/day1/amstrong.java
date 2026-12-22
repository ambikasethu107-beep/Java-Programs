import java.util.Scanner;
public class Amstrong{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        num=sc.nextInt();
        temp=num;
        orginal=num;
        while(temp>0){
            int digit=temp%10;
            len++;
            temp=temp/10;
        }
        while(orginal>0){
            int digit=orginal %10;
            sum += (int)math . pow(digit,len);
            orginal = orginal/10;
        }
        if(num == sum){
            System.out.println(num+"is a Amstrong");
        }
        else{
             System.out.println(num+"is a not Amstrong");
        }
        sc.close();
    }
}