package Food_Delivery_System;

import java.util.*;

class Restaurent {
    int id;
    String Location;
    String name;
    List<MenuItem> menuList = new ArrayList<>();

    public Restaurent(int id, String Location, String name) {
        this.id = id;
        this.Location = Location;
        this.name = name;
    }

    public void addItem(MenuItem m) {
        menuList.add(m);
    }
}

class User {
    String name;
    int id;

    public User(String name, int id) {
        this.id = id;
        this.name = name;
    }

}

class MenuItem {
    String name;
    int id;
    double price;

    public MenuItem(String name, int id, double price) {
        this.name = name;
        this.id = id;
        this.price = price;
    }

    public int getItemId() {
        return id;
    }

    public String getItemName() {
        return name;
    }

    public double getItemPrice() {
        return price;
    }

}

class Cart {
    List<CartItem> cartItemList = new ArrayList<>();
    Restaurent r;
    User u;

    public Cart(User u) {
        this.u = u;
    }

    public void addCartItem(CartItem c) {
        if (cartItemList.isEmpty()) {
            r = c.r;
        }
        if (r.id != c.r.id) {
            System.out.println("Cannot add items from another restaurant");
            return;
        }
        for (CartItem item : cartItemList) {
            if (item.menuItem.getItemId() == c.menuItem.getItemId()) {
                item.increaseQuantity(c.getQuantity());
                return;
            }
        }
        cartItemList.add(c);
    }

    public List<CartItem> getItemList() {
        return cartItemList;
    }

    public double getTotal() {
        double total = 0;
        for (int i = 0; i < cartItemList.size(); i++) {
            total += cartItemList.get(i).getSubtotal();
        }
        return total;
    }

    public boolean isEmpty() {
        if (cartItemList.size() > 0) {
            return false;
        }
        return true;
    }

    public void clearCart() {
        cartItemList.clear();
    }
}

class CartItem {
    MenuItem menuItem;
    Restaurent r;
    int quantity;

    public CartItem(MenuItem menuItem, int quantity, Restaurent r) {
        this.menuItem = menuItem;
        this.quantity = quantity;
        this.r = r;
    }

    public void increaseQuantity(int count) {
        if (count <= 0) {
            throw new IllegalArgumentException("Invalid quantity");
        }

        quantity = quantity + count;
    }

    public void decreaseQuantity() {
        quantity = quantity - 1;
    }

    public double getPrice() {
        return menuItem.getItemPrice();
    }

    public double getSubtotal() {
        return menuItem.getItemPrice() * quantity;
    }

    public int getQuantity() {
        return quantity;
    }

}

class Order {
    int id;
    User user;
    Restaurent r;
    List<OrderItem> orderItems = new ArrayList<>();

    public Order(int id, User user, Restaurent r) {
        this.id = id;
        this.user = user;
        this.r = r;
    }

    public void addOrderItem(OrderItem o) {
        orderItems.add(o);
    }

    public double getTotal() {
        double total = 0;

        for (OrderItem item : orderItems) {
            total += item.getSubtotal();
        }

        return total;
    }

}

class OrderItem {
    private int itemId;
    private String name;
    private double price;
    private int quantity;

    public OrderItem(CartItem item) {
        this.itemId = item.menuItem.getItemId();
        this.name = item.menuItem.getItemName();
        this.price = item.menuItem.getItemPrice();
        this.quantity = item.getQuantity();
    }

    public double getSubtotal() {
        return price * quantity;
    }
}

interface Payment {
    boolean pay(double amount);
}

class UPiPayment implements Payment {
    public boolean pay(double amount) {
        System.out.println("Paid using UPI");
        return true;
    }
}

interface Notification {
    void notifyUser(String msg);
}

class EmailNotification implements Notification {
    public void notifyUser(String msg) {
        System.out.println(msg);
    }
}

class OrderRepository {

    private final List<Order> orders = new ArrayList<>();
    private int nextOrderId = 1;

    public int generateOrderId() {
        return nextOrderId++;
    }

    public void addOrder(Order order) {
        orders.add(order);
    }
}

class CheckoutFacade {
    Cart cart;
    User user;
    Restaurent r;
    OrderRepository or;
    Notification notification;
    Payment payment;

    public CheckoutFacade(Cart cart,
            User user,
            Restaurent r,
            OrderRepository or,
            Notification notification,
            Payment payment) {

        this.cart = cart;
        this.user = user;
        this.r = r;
        this.or = or;
        this.notification = notification;
        this.payment = payment;
    }

    public void proccess() {
        if (cart.isEmpty()) {
            System.out.println("Cart is empty");
            return;
        }
        double total = cart.getTotal();
        List<CartItem> itemList = cart.getItemList();
        if (!payment.pay(total)) {
            System.out.println("Payment failed");
            return;
        }
        int orderId = or.generateOrderId();

        Order o = new Order(orderId, user, r);
        for (int i = 0; i < itemList.size(); i++) {
            OrderItem oi = new OrderItem(itemList.get(i));
            o.addOrderItem(oi);
        }
        or.addOrder(o);
        cart.clearCart();
        notification.notifyUser("Order Placed");
    }
}

public class Main {
    public static void main(String[] args) {
        User u = new User("Sid", 1);
        Restaurent r = new Restaurent(1, "Mumbai", "ShivKrupa");
        MenuItem mi = new MenuItem("Rice", 1, 200);
        r.addItem(mi);
        CartItem ci = new CartItem(mi, 1, r);
        Cart c = new Cart(u);
        c.addCartItem(ci);
        OrderRepository or = new OrderRepository();
        Notification n = new EmailNotification();
        Payment p = new UPiPayment();
        CheckoutFacade cf = new CheckoutFacade(c, u, r, or, n,p);
        cf.proccess();
    }
}
