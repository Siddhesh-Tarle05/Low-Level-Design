package Design_Patterns.Stratergy_Pattern.Q1;

class Shipment {
    private final int shipmentId;
    private final int weight;
    private final String destination;
    Shipment(int shipmentId, int weight, String destination) {
        if (weight <= 0) {
            throw new IllegalArgumentException("Invalid weight");
        }

        this.shipmentId = shipmentId;
        this.weight = weight;
        this.destination = destination;
    }

    public int getShipmentId() {
        return shipmentId;
    }

    public int getWeight() {
        return weight;
    }

    public String getDestination() {
        return destination;
    }
}

interface ShipmentStratergy{
    double calculate(int weight);
}
class StandardShipment implements ShipmentStratergy{
    @Override
    public double calculate(int weight){
        return 40+(weight*10);
    }
}
class ExpressShipment implements ShipmentStratergy{
    @Override
    public double calculate(int weight){
        return 80+(weight*20);
    }
}
class SameDayShipment implements ShipmentStratergy{
    @Override
    public double calculate(int weight){
        return 150+(weight*30);
    }
}

class ManageShipment{
    ShipmentStratergy ss;
    Shipment s;
    public ManageShipment(Shipment s,ShipmentStratergy ss) {
        this.ss=ss;
    }
    
    public void manageShipment(int weight){
        double cost=ss.calculate(weight);
        System.out.println(cost);
    }

}
public class Main {
    public static void main(String[] args) {
        StandardShipment ss= new StandardShipment();
        Shipment s = new Shipment(10, 20, "Pune");
        ManageShipment ms= new ManageShipment(s,ss);
        ms.manageShipment(s.getWeight());
    }
}
