package DAY3;


class LibraryItem {
    int id;
    String title;

    static int count = 0;

    LibraryItem(int i, String t) {
        id = i;
        title = t;
        count++;
    }

    void display() {
        System.out.println(id + " " + title);
    }

    double fee(int days) {
        return 0;
    }
}

class Book extends LibraryItem {
    String author;

    Book(int i, String t, String a) {
        super(i, t);
        author = a;
    }

    double fee(int days) {
        return days * 2;
    }

    void display() {
        super.display();
        System.out.println("Author: " + author);
    }
}

class ReferenceBook extends Book {
    ReferenceBook(int i, String t, String a) {
        super(i, t, a);
    }

    double fee(int days) {
        return -1;
    }
}

class Magazine extends LibraryItem {
    Magazine(int i, String t) {
        super(i, t);
    }

    double fee(int days) {
        return days;
    }
}

public class Inheritance10 {
    public static void main(String[] args) {

        LibraryItem items[] = {
            new Book(101, "Java", "James"),
            new Magazine(102, "Science"),
            new ReferenceBook(103, "Maths", "John")
        };

        for (LibraryItem x : items) {
            x.display();

            if (x.fee(5) == -1)
                System.out.println("Cannot Borrow");
            else
                System.out.println("Late Fee: " + x.fee(5));

            System.out.println();
        }

        System.out.println("Total Items: " + LibraryItem.count);
    }
}
