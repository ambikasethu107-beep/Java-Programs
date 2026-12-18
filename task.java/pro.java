public class Main {
    public static void main(String[] args) {

        String str = "Ambika";
        int count = 0;

        for(int i = 0; i < str.length(); i++) {
            char ch = char.toLowerCase(str.charAt(i));

            if(ch == 'a' || ch == 'e' || ch == 'i' ||
               ch == 'o' || ch == 'u') {
                count++;
            }
        }

        System.out.println("Vowels: " + count);
    }
}