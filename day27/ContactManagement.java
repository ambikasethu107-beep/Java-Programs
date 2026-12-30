
import java.util.*;

public class ContactManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        ArrayList<String> contacts = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            contacts.add(sc.next());
        }

        String search = sc.next();
        String oldName = sc.next();
        String newName = sc.next();
        String delete = sc.next();

        if (contacts.contains(search)) {
            System.out.println("Contact Found: " + search);
        }
        else {
            System.out.println("Contact Not Found: " + search);
        }

        if (contacts.contains(oldName)) {
            int index = contacts.indexOf(oldName);
            contacts.set(index, newName);

            System.out.println("Contact Updated Successfully");
        }

        if (contacts.remove(delete)) {
            System.out.println("Contact Deleted Successfully");
        }

        System.out.println("Final Contacts: " + contacts);
    }
}
