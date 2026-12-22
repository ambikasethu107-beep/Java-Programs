
class FlightManagement {

    private String name;
    private int flightNo;
    private String destination;
    private double ticketPrice;
    private double luggageWeight;

    public static double ticketPrice=0;


    public FlightManagement(String name;int flightNo;String destination;double ticketPrice;double luggageWeight){
        this.name=name;
        this.flightNo=flightNo;
        this.destination=destination;
        this.ticketPrice=ticketPrice;
        this.luggageWeight=luggageWeight;

    }

    void displayDetails() {

        System.out.println(" FLIGHT MANAGEMENT ");

        System.out.println("Name: " + name);
        System.out.println("Flight No: " + flightNo);
        System.out.println("Destination: " + destination);
        System.out.println("Ticket Price: " + ticketPrice);

        if (luggageWeight == 15 ) {
            System.out.println("Luggage Weight: " + luggageWeight);
        } else if(luggageWeight >=15) {
            int n;
            System.out.print(n);
            int luggageWeight=n*100;
            System.out.println("Luggage Weight: "+luggageWeight);
        }
    }
    public class Flight{

    public static void main(String[] args) {

        FlightManagement obj = new FlightManagement();

        obj.name = "Ambika";
        obj.flightNo = 101;
        obj.destination = "Chennai";
        obj.ticketPrice = 2500;
        obj.luggageWeight = 20;

        obj.displayDetails();
    }
}
}