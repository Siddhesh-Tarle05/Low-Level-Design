package LSP.Q2;

// class Rectangle {
//     protected int width;
//     protected int height;

//     public void setWidth(int width) {
//         this.width = width;
//     }

//     public void setHeight(int height) {
//         this.height = height;
//     }

//     public int getArea() {
//         return width * height;
//     }
// }

// class Square extends Rectangle {

//     @Override
//     public void setWidth(int width) {
//         this.width = width;
//     }

//     @Override
//     public void setHeight(int height) {
//         this.height = height;
//         this.width = height;
//     }
// }

// class ShapeService {

//     public void calculateArea(Rectangle r) {
//         r.setWidth(5);
//         r.setHeight(10);

//         System.out.println("Expected Area: 50");
//         System.out.println("Actual Area: " + r.getArea());
//     }
// }

// public class Main {
//     public static void main(String[] args) {

//         ShapeService service = new ShapeService();

//         Rectangle r = new Rectangle();
//         service.calculateArea(r);

//         Rectangle s = new Square();
//         service.calculateArea(s);
//     }
// }
interface Shape{
    double getArea();
}
class Rectangle implements Shape{
    double height;
    double width;
    Rectangle(double height,double width){
        this.height=height;
        this.width=width;
    }
    public void setWidth(int width) {
        this.width = width;
    }
    public void setHeight(int height) {
        this.height = height;
    }
    public double getArea(){
        return height*width;
    }
}
class Square implements Shape{
    double side;
    Square(double side){
        this.side=side;
    }
    public double getArea(){
        return side*side;
    }
}
class ShapeService {

    public void calculateArea(Shape s) {
        System.out.println("Area: " + s.getArea());
    }
}
public class Main {
    public static void main(String[] args) {
        Square s = new Square(10);
        ShapeService ss = new ShapeService();
        ss.calculateArea(s);
    }
}