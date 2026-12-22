package Design_Patterns.Adapter;

// 1. Target interface
interface Payment {
    boolean pay(double amount);
}

// 2. Adaptee - Existing third-party SDK
class RazorpaySDK {

    public boolean makePayment(long amountInPaise) {
        System.out.println(
            "Razorpay processed " + amountInPaise + " paise"
        );
        return true;
    }
}

// 3. Adapter
class RazorpayAdapter implements Payment {

    private final RazorpaySDK razorpay;

    RazorpayAdapter(RazorpaySDK razorpay) {
        this.razorpay = razorpay;
    }

    @Override
    public boolean pay(double amount) {
        long amountInPaise = Math.round(amount * 100);

        return razorpay.makePayment(amountInPaise);
    }
}

// 4. Client
class CheckoutService {

    private final Payment payment;

    CheckoutService(Payment payment) {
        this.payment = payment;
    }

    public void checkout(double amount) {
        if (payment.pay(amount)) {
            System.out.println("Order placed successfully");
        } else {
            System.out.println("Payment failed");
        }
    }
}

public class Main {
    public static void main(String[] args) {

        RazorpaySDK sdk = new RazorpaySDK();

        Payment payment = new RazorpayAdapter(sdk);

        CheckoutService service = new CheckoutService(payment);

        service.checkout(500);
    }
}