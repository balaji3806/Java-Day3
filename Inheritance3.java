package DAY3;


class Vehicle {
    String brand;
    double rent;

    Vehicle() {
        System.out.println("Vehicle Created");
    }

    Vehicle(String b, double r) {
        brand = b;
        rent = r;
        System.out.println("Vehicle Details Created");
    }

    Vehicle(Vehicle v) {
        brand = v.brand;
        rent = v.rent;
        System.out.println("Vehicle Copied");
    }
}

class Car extends Vehicle {
    int seats;
    boolean ac;

    Car() {
        System.out.println("Car Created");
    }

    Car(String b, double r, int s, boolean a) {
        super(b, r);
        seats = s;
        ac = a;
        System.out.println("Car Details Created");
    }

    Car(Car c) {
        super(c);
        seats = c.seats;
        ac = c.ac;
        System.out.println("Car Copied");
    }

    void calculateRent(int days) {
        double total = rent * days;

        if (ac) {
            total = total + total * 10 / 100;
        }

        System.out.println("Total Rent: " + total);
    }

    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Rent: " + rent);
        System.out.println("Seats: " + seats);
        System.out.println("AC: " + ac);
    }
}

public class Inheritance3 {
    public static void main(String[] args) {

        Car c1 = new Car("BMW", 2000, 5, true);

        System.out.println("\nPlaceholder");
        Car c2 = new Car();

        System.out.println("\nCopy");
        Car c3 = new Car(c1);

        System.out.println("\nDetails");
        c1.display();

        c1.calculateRent(3);
    }
}
