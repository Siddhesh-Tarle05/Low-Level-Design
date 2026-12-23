package Design_Patterns.State_Pattern;

class Food{
    State s;
    String name;
    double price;
    Food(State s,String name,double price){
        this.s= s;
        this.name=name;
        this.price=price;
    }
    public void setState(State s){
        this.s=s;
    }
}
interface State{
    void prepareOrder();
    void dispatchOrder();
    void deliverOrder();
    void cancelOrder();
}
class Placed implements State{
    Food f;

    public Placed(Food f) {
        this.f =f;
        f.setState(this);
    }
    public void prepareOrder(){
        System.out.println("Order has been placed will start preprimng soon");
        f.setState(new preparing(f));
    }
    public void dispatchOrder(){
        System.out.println("Order not prepared yet");
    }
    public void deliverOrder(){
        System.out.println("Order not prepared yet");
    }
    public void cancelOrder(){
        System.out.println();
    }
}
class preparing implements State{
    Food f;
    public preparing(Food f) {
        this.f =f;
    }
    public void prepareOrder(){
        System.out.println("Order is being prepared");
    }
    public void dispatchOrder(){
        System.out.println("Order not prepared yet");
    }
    public void deliverOrder(){
        System.out.println("Order not prepared yet");
    }
    public void cancelOrder(){
        System.out.println();
    }
}
class Dispatched implements State{
    Food f;
    public Dispatched(Food f) {
        this.f =f;
    }
    public void prepareOrder(){
        System.out.println("Order already prepared");
    }
    public void dispatchOrder(){
        System.out.println("Order dispatched");
        f.setState(this);
    }
    public void deliverOrder(){
        System.out.println("Order will be delivered soon");
    }
    public void cancelOrder(){
        System.out.println();
    }
}
class Delivered implements State{
    Food f;
    public Delivered(Food f) {
        this.f =f;
    }
    public void prepareOrder(){
        System.out.println("Order already prepared");
    }
    public void dispatchOrder(){
        System.out.println("Order already dispatched");
    }
    public void deliverOrder(){
         f.setState(this);
        System.out.println("Order delivered");
    }
    public void cancelOrder(){
        System.out.println();
    }
}
class Cancelled implements State{
    Food f;
    public Cancelled(Food f) {
        this.f =f;
    }
    public void prepareOrder(){
        System.out.println("Order already prepared");
    }
    public void dispatchOrder(){
        System.out.println("Order already dispatched");
    }
    public void deliverOrder(){
        System.out.println("Order delivered");
    }
    public void cancelOrder(){
        f.setState(this);
        System.out.println("Order Cancelled");
    }
}

public class Main {
    public static void main(String[] args) {
        
    }
}
