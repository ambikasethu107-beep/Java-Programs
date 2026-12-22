import java.util.Scanner;
class Studend{
    public static void main(String[]args){
        int a1,a2,a3,a4,a5;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the 5 subject mark:");
        a1=sc.nextInt();
        a2=sc.nextInt();
        a3=sc.nextInt();
        a4=sc.nextInt();
        a5=sc.nextInt();
        float avg=(a1+a2+a3+a4+a5)/5;
        if(100<=avg && avg>=91){
            System.out.println("Grade A");
        }
        else if(90<=avg && avg>=81){
             System.out.println("Grade B");
              }
       else if(80<=avg && avg>=71){
         System.out.println("Grade c");
       }
       else if(70<=avg && avg>=61){
        System.out.println("Grade D");
       }else if(60<=avg && avg>=51){
        System.out.println("Grade E");
    }else{
        System.out.println("you are filled");}
    }
}