
abstract class Shape {

    abstract double area();

    abstract double perimeter();
}

class Circle extends Shape {

    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    double area() {
        return 3.14 * radius * radius;
    }

    double perimeter() {
        return 2 * 3.14 * radius;
    }
}

class Main {

    public static void main(String[] args) {

        Circle c = new Circle(5);

        System.out.println("Area: " + c.area());

        System.out.println("Perimeter: " + c.perimeter());
    }
}
