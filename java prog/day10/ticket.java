
import java.util.Scanner;

class Ticket {

    String customerName;

    void getCustomer(String name) {
        customerName = name;
    }
}

class Bus extends Ticket {

    int price = 50;

    void booking(int count) {

        System.out.println("\n===== BUS TICKET BOOKING =====");
        System.out.println("Customer Name: " + customerName);
        System.out.println("Ticket Price: Rs." + price);
        System.out.println("Number of Tickets: " + count);
        System.out.println("Total Amount: Rs." + (price * count));
        System.out.println("Bus Ticket Booked Successfully!");
    }
}

class Train extends Ticket {

    int price = 100;

    void booking(int count) {

        System.out.println("\n===== TRAIN TICKET BOOKING =====");
        System.out.println("Customer Name: " + customerName);
        System.out.println("Ticket Price: Rs." + price);
        System.out.println("Number of Tickets: " + count);
        System.out.println("Total Amount: Rs." + (price * count));
        System.out.println("Train Ticket Booked Successfully!");
    }
}

class TicketBooking {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== TICKET BOOKING SYSTEM =====");

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.println("\n1. Bus");
        System.out.println("2. Train");

        System.out.print("Choose Ticket Type: ");
        int choice = sc.nextInt();

        System.out.print("Enter Number of Tickets: ");
        int count = sc.nextInt();

        if (count <= 0) {
            System.out.println("Invalid Ticket Count!");
            sc.close();
            return;
        }

        switch (choice) {

            case 1:
                Bus b = new Bus();
                b.getCustomer(name);
                b.booking(count);
                break;

            case 2:
                Train t = new Train();
                t.getCustomer(name);
                t.booking(count);
                break;

            default:
                System.out.println("Invalid Choice!");
        }

        sc.close();
    }
}
