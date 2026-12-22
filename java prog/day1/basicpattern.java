import java.util.Scanner;
public class Pattern{
    public static void main(String[]args){
    for(int i=0; i<5; i++){
        System.out.println("Row"+(i+1)+" ");
    
    for(int j=0;j<=i;j++){
    if(j >= 4-i && j >= 4+i){
     System.out.println(" *");
    }
    else {
      System.out.println(" "); 
    }
    
    }
    System.out.println();
    }}
    }