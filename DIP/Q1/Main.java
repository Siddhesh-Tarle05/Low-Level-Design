// package DIP.Q1;

// class RazorpayPayment {
//     public boolean pay(double amount) {
//         System.out.println("Razorpay payment: " + amount);
//         return true;
//     }
// }

// class MySQLRepository {
//     public void saveOrder(int orderId) {
//         System.out.println("Order saved to MySQL");
//     }
// }

// class EmailNotification {
//     public void send(String message) {
//         System.out.println("Email: " + message);
//     }
// }

// class CheckoutService {
//     private final RazorpayPayment payment =
//         new RazorpayPayment();

//     private final MySQLRepository repository =
//         new MySQLRepository();

//     private final EmailNotification notification =
//         new EmailNotification();

//     public void checkout(int orderId, double amount) {
//         if (payment.pay(amount)) {
//             repository.saveOrder(orderId);
//             notification.send("Order placed successfully");
//         }
//     }
// }

// public class Main {
//     public static void main(String[] args) {
//         CheckoutService service = new CheckoutService();
//         service.checkout(101, 5000);
//     }
// }

package DIP.Q1;
class Order{
    private int orderId;
    private double amount;
    Order(int orderId,double amount){
        this.orderId=orderId;
        this.amount=amount;
    }
    public int getOrderId(){
        return orderId;
    }
    public double getAmount(){
        return amount;
    }
}
interface Payment{
    boolean pay(double amount);
}
interface Database{
    void saveOrder(int orderId);
}
interface Notification{
    void send(String message);
}
class RazorpayPayment implements Payment {
    @Override
    public boolean pay(double amount) {
        System.out.println("Razorpay payment: " + amount);
        return true;
    }
}
class StripePayment implements Payment {
    @Override
    public boolean pay(double amount) {
        System.out.println("Stripe payment: " + amount);
        return true;
    }
}
class MySQLRepository implements Database{
    public void saveOrder(int orderId) {
        System.out.println("Order saved to MySQL");
    }
}
class MongoDBRepository implements Database{
    public void saveOrder(int orderId) {
        System.out.println("Order saved to MongoDB");
    }
}
class EmailNotification implements Notification{
    public void send(String message) {
        System.out.println("Email: " + message);
    }
}
class SMSNotification implements Notification{
    public void send(String message) {
        System.out.println("SMS: " + message);
    }
}
class CheckoutService {
    private Payment payment;
    private Database repository;
    private Notification notification;

    CheckoutService(Payment payment,Database repository,Notification notification) {
        this.payment=payment;
        this.repository=repository;
        this.notification=notification;
    }
    
    public void checkout(Order o) {
        if (payment.pay(o.getAmount())) {
            repository.saveOrder(o.getOrderId());
            notification.send("Order placed successfully");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        StripePayment p = new StripePayment();
        Database d = new MongoDBRepository();
        Notification n = new SMSNotification();
        CheckoutService cs = new CheckoutService(p,d,n);
        Order o = new Order(100, 100000);
        cs.checkout(o);
    }
}
