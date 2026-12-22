package Design_Patterns.Observer.Q1;
import java.util.ArrayList;
import java.util.List;
interface Observer {
    void update(String productName);
}
class Customer implements Observer {

    private final String name;

    Customer(String name) {
        this.name = name;
    }

    @Override
    public void update(String productName) {
        System.out.println(
            name + " notified: " + productName + " is back in stock"
        );
    }
}
interface Subject {

    void subscribe(Observer observer);

    void unsubscribe(Observer observer);
}


class Product implements Subject {

    private final String name;
    private int stock;

    private final List<Observer> observers = new ArrayList<>();

    Product(String name, int stock) {
        this.name = name;
        this.stock = stock;
    }

    @Override
    public void subscribe(Observer observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    @Override
    public void unsubscribe(Observer observer) {
        observers.remove(observer);
    }

    private void notifyObservers() {
        for (Observer observer : new ArrayList<>(observers)) {
            observer.update(name);
        }
    }

    public void setStock(int stock) {

        if (stock < 0) {
            throw new IllegalArgumentException("Invalid stock");
        }

        int previousStock = this.stock;
        this.stock = stock;

        if (previousStock == 0 && stock > 0) {
            notifyObservers();
        }
    }
}
public class Main {
    public static void main(String[] args) {

        Product laptop = new Product("Laptop", 0);

        Observer c1 = new Customer("Siddhesh");
        Observer c2 = new Customer("Rahul");
        Observer c3 = new Customer("Amit");

        laptop.subscribe(c1);
        laptop.subscribe(c2);
        laptop.subscribe(c3);

        laptop.unsubscribe(c2);

        laptop.setStock(10);
    }
}