import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        String s1 = "Dormitory";
        String s2 = "Dirtyroom";
        int count=0;
        for(int i=0;i<s1.length();i++){
            for(int j=0;j<s2.length();j++){
                if(s1.charAt(i)==s2.charAt(j)){
                    count++;
                    break;
                }
            }
        }




        if (count==s1.length()) {
            System.out.println(" Anagrams");
        } else {
            System.out.println("Not Anagrams");
        }
    }
}