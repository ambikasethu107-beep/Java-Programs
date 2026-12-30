class Vehicle {
    String brand;
    int speed;

    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed);
    }
}

class Car extends Vehicle {
    int price;

    void show() {
        display();
        System.out.println("Price: " + price);
    }
}

class VehicleManagement {
    public static void main(String[] args) {

        Car c = new Car();

        c.brand = "BMW";
        c.speed = 120;
        c.price = 5000000;

        c.show();
    }
}
