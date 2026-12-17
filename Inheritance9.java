package DAY3;


class Notification {
    String name;
    String message;

    Notification(String n, String m) {
        name = n;
        message = m;
    }
}

class Email extends Notification {
    String subject;

    Email(String n, String m, String s) {
        super(n, m);
        subject = s;
    }

    Email(Email e) {
        super(e.name, e.message);
        subject = e.subject;
    }

    void send() {
        System.out.println("Email: " + message);
        System.out.println("Subject: " + subject);
    }
}

class SMS extends Notification {
    int limit;

    SMS(String n, String m, int l) {
        super(n, m);
        limit = l;
    }

    void send() {
        System.out.println("SMS: " + message.substring(0, Math.min(message.length(), limit)));
    }
}

class Push extends Notification {
    String priority;

    Push(String n, String m, String p) {
        super(n, m);
        priority = p;
    }

    void send() {
        System.out.println("Push: " + message);
        System.out.println("Priority: " + priority);
    }
}

public class Inheritance9 {
    public static void main(String[] args) {

        Email e = new Email("Balaji", "Hello Welcome", "Greeting");
        Email e2 = new Email(e);

        SMS s = new SMS("Balaji", "Hello Welcome", 5);

        Push p = new Push("Balaji", "Hello Welcome", "High");

        e2.send();
        s.send();
        p.send();
    }
}
