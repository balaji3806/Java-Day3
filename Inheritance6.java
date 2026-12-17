package DAY3;


class Institution {
    Institution() {
        System.out.println("Institution Created");
    }

    void clean() {
        System.out.println("Institution Cleaned");
    }
}

class College extends Institution {
    College() {
        System.out.println("College Created");
    }

    void clean() {
        System.out.println("College Cleaned");
        super.clean();
    }
}

class Department extends College {
    Department() {
        System.out.println("Department Created");
    }

    void clean() {
        System.out.println("Department Cleaned");
        super.clean();
    }
}

public class Inheritance6 {
    public static void main(String[] args) {

        Department d = new Department();

        d.clean();
    }
}
