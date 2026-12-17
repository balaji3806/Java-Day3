package DAY3;


class Person {
    String name;
    int age;

    Person(String n, int a) {
        name = n;
        age = a;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student extends Person {
    int roll;
    String dept;

    Student(String n, int a, int r, String d) {
        super(n, a);
        roll = r;
        dept = d;
    }

    void display() {
        super.display();
        System.out.println("Roll: " + roll);
        System.out.println("Department: " + dept);
    }
}

class GraduateStudent extends Student {
    double cgpa;
    String thesis;

    GraduateStudent(String n, int a, int r, String d, double c, String t) {
        super(n, a, r, d);
        cgpa = c;
        thesis = t;
    }

    void display() {
        super.display();
        System.out.println("CGPA: " + cgpa);
        System.out.println("Thesis: " + thesis);

        if (cgpa >= 8.5)
            System.out.println("Distinction");
        else if (cgpa >= 7)
            System.out.println("First Class");
        else
            System.out.println("Pass");

        System.out.println();
    }
}

public class Inheritance4 {
    public static void main(String[] args) {

        GraduateStudent s1 = new GraduateStudent("Balaji", 20, 101, "AIML", 9.0, "AI");
        GraduateStudent s2 = new GraduateStudent("Vineesh", 21, 102, "CSE", 7.5, "ML");
        GraduateStudent s3 = new GraduateStudent("Ranjith", 22, 103, "IT", 6.5, "Data Science");

        s1.display();
        s2.display();
        s3.display();
    }
}
