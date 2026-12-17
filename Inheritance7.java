package DAY3;


abstract class Shape {
    abstract double area();
}

class Circle extends Shape {
    double area() {
        return 3.14 * 5 * 5;
    }
}

class Rectangle extends Shape {
    double area() {
        return 10 * 5;
    }
}

class Triangle extends Shape {
    double area() {
        return 0.5 * 8 * 6;
    }
}

public class Inheritance7 {
    public static void main(String[] args) {

        Shape s[] = {
            new Circle(),
            new Rectangle(),
            new Triangle()
        };

        double max = 0;
        int pos = 0;

        for (int i = 0; i < 3; i++) {
            System.out.println("Area: " + s[i].area());

            if (s[i].area() > max) {
                max = s[i].area();
                pos = i;
            }
        }

        System.out.println("Largest Area: " + max);
    }
}
