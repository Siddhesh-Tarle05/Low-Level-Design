package Design_Patterns.Singleton_Pattern.Q1;

import java.util.*;

class Logger {
    private List<String> logs = new ArrayList<>();
    private static Logger instance;

    private Logger() {
        System.out.println("Logger instance created");
    }

    static public Logger createLogger() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    public void addMessages(String s) {
        logs.add(s);
    }

    public void DisplayMessages() {
        for (int i = 0; i < logs.size(); i++) {
            System.out.println(logs.get(i));
        }
    }
}

class UserService {
    Logger l;

    public UserService(Logger l) {
        this.l = l;
    }

    public void createUser() {
        String msg = "User created successfully";
        System.out.println(msg);
        l.addMessages(msg);
    }
}

class PaymentService {
    Logger l;

    public PaymentService(Logger l) {
        this.l = l;
    }

    public void Pay() {
        String msg = "Payment successful";
        System.out.println(msg);
        l.addMessages(msg);
    }
}

class OrderService {
    Logger l;

    public OrderService(Logger l) {
        this.l = l;
    }

    public void PlaceOrder() {
        String msg = "Order Placed successful";
        System.out.println(msg);
        l.addMessages(msg);
    }
}

public class Main {
    public static void main(String[] args) {
        Logger instance = Logger.createLogger();
        UserService u = new UserService(instance);
        u.createUser();
        OrderService os = new OrderService(instance);
        os.PlaceOrder();
        PaymentService ps = new PaymentService(instance);
        ps.Pay();
        instance.DisplayMessages();

        Logger l1 = Logger.createLogger();
        Logger l2 = Logger.createLogger();
        Logger l3 = Logger.createLogger();

        System.out.println(l1 == l2);
        System.out.println(l2 == l3);

    }
}
