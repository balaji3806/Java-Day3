package DAY3;


class Product {
    int id;
    String name;
    double price;

    Product(int i, String n, double p) {
        id = i;
        name = n;
        price = p;
    }

    double finalPrice() {
        return price;
    }
}

class ElectronicProduct extends Product {
    ElectronicProduct(int i, String n, double p) {
        super(i, n, p);
    }

    double finalPrice() {
        return price + (price * 18 / 100);
    }
}

class Smartphone extends ElectronicProduct {
    int ram;
    int storage;

    Smartphone(int i, String n, double p, int r, int s) {
        super(i, n, p);
        ram = r;
        storage = s;
    }

    double finalPrice() {
        return super.finalPrice() - 2000;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
        System.out.println("RAM: " + ram);
        System.out.println("Storage: " + storage);
        System.out.println("Final Price: " + finalPrice());
    }
}

public class Inheritance5 {
    public static void main(String[] args) {

        Smartphone s = new Smartphone(101, "Samsung", 20000, 8, 128);

        s.display();
    }
}

