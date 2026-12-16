// E-commerce Discount Management System
// Difficulty: MediumAn e-commerce application provides different discounts to customers.
// Requirements
// The system should store order ID, customer name and order amount.

// Initially, it supports the following discounts:
// Discount type	Calculation
// Regular discount	5%
// Premium discount	15%
// Festival discount	20%
// No discount	0%
// The system should calculate the discount amount, calculate the final payable amount, generate an invoice and save the order to a simulated database.

// A separate service should coordinate the complete checkout process.
// New requirement
// Introduce a Flat ₹500 discount for orders worth ₹3,000 or more without modifying the existing checkout service or discount implementations.
// Expected output
// Order ID: 101
// Original Amount: 5000.0
// Discount Amount: 750.0
// Final Amount: 4250.0
// Invoice generated
// Order saved successfully

// Constraints
// - Follow SRP and OCP.
// - Use runtime polymorphism.
// - Use non-static methods.
// - Avoid unnecessary classes.
// - Only one discount should apply to an order.

package OCP.Q2;

class Order {
    private int orderID;
    private String customerName;
    private double amount;

    Order(int orderID, String customerName, double amount) {
        this.orderID = orderID;
        this.customerName = customerName;
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }

    public int getOrderID() {
        return orderID;
    }
}

interface Discount {
    double applyDiscount(double amount);
}

class RegularDiscount implements Discount {
    @Override
    public double applyDiscount(double amount) {
        double discount = (amount * 5) / 100;
        System.out.println("Regular Discount: " + discount);
        return amount - discount;
    }
}

class PremiumDiscount implements Discount {
    @Override
    public double applyDiscount(double amount) {
        double discount = (amount * 15) / 100;
        System.out.println("Premium Discount: " + discount);
        return amount - discount;
    }
}

class FestivalDiscount implements Discount {
    @Override
    public double applyDiscount(double amount) {
        double discount = (amount * 20) / 100;
        System.out.println("Festival Discount: " + discount);
        return amount - discount;
    }
}
class ConditionalDiscount implements Discount{
    @Override
    public double applyDiscount(double amount) {
        return amount >= 3000 ? amount - 500 : amount;
    }
}

class GenerateInvoice {
    public void generateInvoice(Order o, double finalPrice) {
        System.out.println("Invoice Generated");
    }
}

class OrderRepository {
    public void saveToDB(Order o, double finalPrice) {
        System.out.println("order saved to DB");
    }
}

class OrderService {
    public void PlaceOrder(Order o) {
        FestivalDiscount fd = new FestivalDiscount();
        GenerateInvoice g = new GenerateInvoice();
        OrderRepository or = new OrderRepository();
        double finalPrice = fd.applyDiscount(o.getAmount());
        System.out.println("Final Price: "+finalPrice);
        g.generateInvoice(o, finalPrice);
        or.saveToDB(o, finalPrice);
    }

}

public class Main {
    public static void main(String[] args) {
        Order o = new Order(1, "Sid", 1000);
        System.out.println("OrderID: "+o.getOrderID());
        System.out.println("Original Price: "+o.getAmount());
        OrderService os = new OrderService();
        os.PlaceOrder(o);
    }
}
