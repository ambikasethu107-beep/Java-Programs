
import java.util.Scanner;

class Patient {
    int id;
    Patient next;

    Patient(int id) {
        this.id = id;
        next = null;
    }
}

public class HospitalQueue {

    static Patient head = null;

    static void emergency(int id) {
        Patient newNode = new Patient(id);
        newNode.next = head;
        head = newNode;

        System.out.println("Emergency Patient Registered Successfully");
    }

    static void normal(int id) {
        Patient newNode = new Patient(id);

        if (head == null) {
            head = newNode;
        } else {
            Patient temp = head;

            while (temp.next != null) {
                temp = temp.next;
            }

            temp.next = newNode;
        }

        System.out.println("Patient Registered Successfully");
    }

    static void discharge(int id) {
        if (head == null) {
            System.out.println("No Patients Available");
            return;
        }

        if (head.id == id) {
            head = head.next;
            System.out.println("Patient Discharged Successfully");
            return;
        }

        Patient temp = head;

        while (temp.next != null && temp.next.id != id) {
            temp = temp.next;
        }

        if (temp.next == null) {
            System.out.println("Patient Not Found");
        } else {
            temp.next = temp.next.next;
            System.out.println("Patient Discharged Successfully");
        }
    }

    static void search(int id) {
        Patient temp = head;
        int position = 1;

        while (temp != null) {
            if (temp.id == id) {
                System.out.println("Patient Found!");
                System.out.println("Patient ID: " + id);
                System.out.println("Queue Position: " + position);
                return;
            }

            temp = temp.next;
            position++;
        }

        System.out.println("Patient Not Found");
    }

    static void display() {
        if (head == null) {
            System.out.println("No Patients Available");
            return;
        }

        Patient temp = head;

        System.out.println("Current Patient Queue:");

        while (temp != null) {
            System.out.print(temp.id + " -> ");
            temp = temp.next;
        }

        System.out.println("NULL");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Emergency Registration");
            System.out.println("2. Normal Registration");
            System.out.println("3. Patient Discharge");
            System.out.println("4. Search Patient");
            System.out.println("5. Display Queue");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            if (choice == 6) {
                System.out.println("Thank You!");
                break;
            }

            if (choice >= 1 && choice <= 4) {
                System.out.print("Enter Patient ID: ");
                int id = sc.nextInt();

                switch (choice) {
                    case 1:
                        emergency(id);
                        break;
                    case 2:
                        normal(id);
                        break;
                    case 3:
                        discharge(id);
                        break;
                    case 4:
                        search(id);
                        break;
                }
            } else if (choice == 5) {
                display();
            } else {
                System.out.println("Invalid Choice");
            }
        }

        sc.close();
    }
}
