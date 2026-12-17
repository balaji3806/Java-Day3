package DAY3;


class Staff {
    int id;
    String name;
    double salary;

    Staff(int i, String n, double s) {
        id = i;
        name = n;
        salary = s;
    }

    double pay() {
        return salary;
    }

    void display() {
        System.out.println(id + " " + name + " " + pay());
    }
}

class Doctor extends Staff {
    Doctor(int i, String n, double s) {
        super(i, n, s);
    }

    double pay() {
        return salary + 5000;
    }
}

class Nurse extends Staff {
    Nurse(int i, String n, double s) {
        super(i, n, s);
    }

    double pay() {
        return salary + 2000;
    }
}

class Technician extends Staff {
    Technician(int i, String n, double s) {
        super(i, n, s);
    }

    double pay() {
        return salary + 1000;
    }
}

public class Inheritance8 {
    public static void main(String[] args) {

        Staff s[] = {
            new Doctor(101, "Arun", 30000),
            new Nurse(102, "Priya", 20000),
            new Technician(103, "Kumar", 25000)
        };

        for (Staff x : s) {
            x.display();
        }
    }
}
