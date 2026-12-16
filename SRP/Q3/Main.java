// E-commerce Order Processing System
// Difficulty: Medium

// Design an order processing system with the following requirements:
// - Store order ID, customer name, product price and quantity.
// - Calculate the total amount, including 18% GST.
// - Process payment.
// - Generate an invoice.
// - Save the order to a simulated database.
// - Send an order confirmation notification.
// - Coordinate the complete order placement process.
// If payment fails, the invoice, database saving and confirmation notification should not execute.
// Expected output
// Order ID: 101
// Subtotal: 2000.0
// GST: 360.0
// Total Amount: 2360.0

// Payment successful
// Invoice generated
// Order saved to database
// Confirmation sent
// Order placed successfully
// Constraints
// Use encapsulation, non-static methods and SRP. Simulate payment using a boolean success or failure result.

package SRP.Q3;

class Order {
    private int OrderID;
    private String CustomerName;
    private double ProductPrice;
    private int ProductQuantity;

    Order(int OrderID, String CustomerName, double ProductPrice, int ProductQuantity) {
        this.OrderID = OrderID;
        this.CustomerName = CustomerName;
        this.ProductPrice = ProductPrice;
        this.ProductQuantity = ProductQuantity;
    }

    public int getProductQuantity() {
        return ProductQuantity;
    }

    public double getProductPrice() {
        return ProductPrice;
    }

    public int getOrderID() {
        return OrderID;
    }
}

// class CalculateAmount {
//     public double CalculateAmount(Order o) {
//         double amt = o.getProductQuantity() * o.getProductPrice();
//         System.out.println("Subtotal: " + amt);
//         return amt;
//     }
// }

// class CalculateGST {
//     public double CalculateGST(Order o) {
//         double amt = 18 * (o.getProductQuantity() * o.getProductPrice()) / 100;
//         System.out.println("GST: " + amt);
//         return amt;
//     }
// }

// class CalculateTotalAmount {
//     private final CalculateAmount ca = new CalculateAmount();
//     private final CalculateGST cg = new CalculateGST();

//     public double CalculateTotalAmount(Order o) {
//         double amt = ca.CalculateAmount(o) + cg.CalculateGST(o);
//         System.out.println("Total Amount: " + amt);
//         return amt;
//     }
// }

// SRP means one responsibility per class, not one operation or method per class.

class OrderCalculator {

    public double calculateSubtotal(Order o) {
        return o.getProductQuantity() * o.getProductPrice();
    }

    public double calculateGST(double subtotal) {
        return subtotal * 0.18;
    }

    public double calculateTotal(Order o) {
        double subtotal = calculateSubtotal(o);
        double gst = calculateGST(subtotal);

        return subtotal + gst;
    }
}

class PaymentProcessor {
    public boolean ProcessPayment(Order o, double amt, double expectedAmt) {
        if (amt == expectedAmt) {
            System.out.println("processing payment of order " + o.getOrderID());
            System.out.println("payment Sucessfull");
            return true;
        }else{
            System.out.println("payment Failed");
            return false;
        }

    }
}

class GenerateInvoice {
    public void GenerateInvoice(Order o) {
        System.out.println("Invoice Generated");
    }
}

class OrderRepository {
    public void SaveToDB(Order o) {
        System.out.println("order saved to DB");
    }
}

class NotificationService {
    public void SendConfirmation(Order o) {
        System.out.println("Order placed successfully");
    }
}

class OrderService {
    OrderCalculator oc = new OrderCalculator();
    PaymentProcessor pp = new PaymentProcessor();
    GenerateInvoice g = new GenerateInvoice();
    OrderRepository or = new OrderRepository();
    NotificationService ns = new NotificationService();

    public void PlaceOrder(Order o,double amt) {
        double expectedAmt=oc.calculateTotal(o);
        if (!pp.ProcessPayment(o,amt,expectedAmt)) {
            throw new Error("Payment not processed");
        }
        g.GenerateInvoice(o);
        or.SaveToDB(o);
        ns.SendConfirmation(o);
    }
}

public class Main {
    public static void main(String[] args) {
        Order o = new Order(10, "Sid", 100, 3);
        OrderService os = new OrderService();
        os.PlaceOrder(o,354.0);
    }
}
