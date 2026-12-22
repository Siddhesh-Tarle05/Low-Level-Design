
package Design_Patterns.Decorator_Pattern.Q1;
interface Pizza {
    int getCost();
    String getDescription();
}
class BasicPizza implements Pizza {

    @Override
    public int getCost() {
        return 100;
    }

    @Override
    public String getDescription() {
        return "Basic Pizza";
    }
}
abstract class PizzaDecorator implements Pizza {

    protected final Pizza pizza;

    PizzaDecorator(Pizza pizza) {
        this.pizza = pizza;
    }
}
class CheeseDecorator extends PizzaDecorator {

    CheeseDecorator(Pizza pizza) {
        super(pizza);
    }

    @Override
    public int getCost() {
        return pizza.getCost() + 30;
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + ", Cheese";
    }
}
class MushroomDecorator extends PizzaDecorator {

    MushroomDecorator(Pizza pizza) {
        super(pizza);
    }

    @Override
    public int getCost() {
        return pizza.getCost() + 40;
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + ", Mushroom";
    }
}
class OliveDecorator extends PizzaDecorator {

    OliveDecorator(Pizza pizza) {
        super(pizza);
    }

    @Override
    public int getCost() {
        return pizza.getCost() + 20;
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + ", Olives";
    }
}
public class Main {
    public static void main(String[] args) {

        Pizza p = new BasicPizza();

        p = new CheeseDecorator(p);
        p = new MushroomDecorator(p);
        p = new OliveDecorator(p);

        System.out.println(p.getDescription());
        System.out.println(p.getCost());
    }
}