import java.util.Arrays;
public class Basic2DArray{
    public static void main(String[] args){
        int [][] array=new int[2][3];
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<array[0].length;i++){
           for(int j=0;j<array[0].length;j++){
          System.out.print(  array[i][j]+""); 
        } 
        }
        System.out.print(Arrays.deepToString(array));
        sc.close();
    }
}