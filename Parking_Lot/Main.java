package Parking_Lot;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;
enum SpotType {
    MOTORCYCLE,
    COMPACT,
    LARGE
}
enum TicketStatus {
    ACTIVE,
    PAID,
    CLOSED
}
enum VehicleType {
    MOTORCYCLE(1),
    CAR(2),
    TRUCK(3);

    private final int minimumSpotRank;

    VehicleType(int rank) {
        this.minimumSpotRank = rank;
    }

    public int getMinimumSpotRank() {
        return minimumSpotRank;
    }
}
class ParkingLot {
    private List<ParkingFloor> floors = new ArrayList<>();

    public ParkingLot(List<ParkingFloor> floors) {
        this.floors=floors;
    }
    public List<ParkingFloor> getFloors(){
        return floors;
    }
}

class ParkingFloor {
    private List<ParkingSpot> spots = new ArrayList<>();
    private int floorNumber;

    public ParkingFloor(int floorNum) {
        floorNumber=floorNum;
    }
    
    public List<ParkingSpot> getSpots() {
        return spots;
    }
    public void addSpot(ParkingSpot s) {
        spots.add(s);
    }
}

class ParkingSpot {
    private SpotType s;
    private Vehicle v;

    public boolean isOccupied() {
        return v != null;
    }

    public int getRank() {
        return s.ordinal() + 1;
    }

    public SpotType getSpotType() {
        return s;
    }

    public void parkVehicle(Vehicle vehicle) {
        this.v = vehicle;
    }

    public void removeVehicle() {
        this.v = null;
    }

    public ParkingSpot(SpotType s, Vehicle v) {
        this.s = s;
        this.v = v;
    }
    public ParkingSpot(SpotType s) {
        this.s = s;
    }
}
interface PricingStrategy {
    double calculateFee(long durationInHours);
}

class MotorcyclePricing implements PricingStrategy {
    public double calculateFee(long hours) {
        return hours * 20;
    }
}

class CarPricing implements PricingStrategy {
    public double calculateFee(long hours) {
        return hours * 40;
    }
}

class TruckPricing implements PricingStrategy {
    public double calculateFee(long hours) {
        return hours * 80;
    }
}

class FeeCalculater {
    public double calculateFee(LocalDateTime entryTime, LocalDateTime exitTime,PricingStrategy pricingStrategy) {
        long minutes = Duration.between(
                entryTime, exitTime
        ).toMinutes();
        if (minutes < 0) {
            throw new IllegalArgumentException("Invalid exit time");
        }
        long hours = (minutes + 59) / 60;

        double amount = pricingStrategy.calculateFee(hours);
        return amount;
    }
}

class Vehicle {
    private String vehicleNumber;
    private VehicleType vehicleType;

    public Vehicle(String vehicleNumber, VehicleType vehicleType) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
    }

    public int getRank() {
        return vehicleType.getMinimumSpotRank();
    }
    public VehicleType getVehicleType(){
        return vehicleType;
    }
}
class BestFitAllocationStrategy {
    public ParkingSpot allocate(Vehicle vehicle, List<ParkingFloor> floors) {
        ParkingSpot bestSpot = null;
        for (int i = 0; i < floors.size(); i++) {
            ParkingFloor floor = floors.get(i);
            for (int j = 0; j < floor.getSpots().size(); j++) {
                ParkingSpot p = floor.getSpots().get(j);
                if (!p.isOccupied() && vehicle.getRank() <= p.getRank()) {
                    if (bestSpot == null || p.getRank() < bestSpot.getRank()) {
                        bestSpot = p;
                    }
                }
            }
        }
        return bestSpot;
    }
}
class ParkingTicket {
    private String ticketId;
    private Vehicle vehicle;
    private ParkingSpot parkingSpot;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private double parkingFee;
    private TicketStatus status;

    public ParkingTicket(String ticketId,
                         Vehicle vehicle,
                         ParkingSpot parkingSpot) {

        this.ticketId = ticketId;
        this.vehicle = vehicle;
        this.parkingSpot = parkingSpot;
        this.entryTime = LocalDateTime.now();
        this.status = TicketStatus.ACTIVE;
    }

    public void closeTicket(double fee) {
        this.exitTime = LocalDateTime.now();
        this.parkingFee = fee;
        this.status = TicketStatus.PAID;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public ParkingSpot getParkingSpot() {
        return parkingSpot;
    }
}
class PricingStrategyFactory {
    public static PricingStrategy getStrategy(VehicleType type) {
        switch (type) {
            case MOTORCYCLE:
                return new MotorcyclePricing();

            case CAR:
                return new CarPricing();

            case TRUCK:
                return new TruckPricing();

            default:
                throw new IllegalArgumentException("Invalid vehicle type");
        }
    }
}
interface PaymentStrategy {
    boolean pay(double amount);
}

class UPiPayment implements PaymentStrategy {
    public boolean pay(double amount) {
        System.out.println("Paid using UPI");
        return true;
    }
}
class PaymentFactory {
    public static PaymentStrategy getPaymentStrategy(String type) {
        switch(type.toUpperCase()) {
            case "UPI":
                return new UPiPayment();
            default:
                throw new IllegalArgumentException("Invalid payment type");
        }
    }
}
class PaymentService{
    public boolean Payment(double amount,PaymentStrategy p){
        p.pay(amount);
        return true;
    }
}

class ParkingFacade {
    ParkingLot p;
    public ParkingFacade(ParkingLot p) {
        this.p=p;
    }
    
    BestFitAllocationStrategy bestfit= new BestFitAllocationStrategy();
    FeeCalculater feeCalculater= new FeeCalculater();
    PaymentFactory paymentFactory = new PaymentFactory();
    PricingStrategyFactory pricingStrategyFactory = new PricingStrategyFactory();
    public ParkingTicket parkVehicle(Vehicle vehicle) {
        ParkingSpot parkingSpot=bestfit.allocate(vehicle, p.getFloors());
        ParkingTicket parkingTicket=new ParkingTicket("1", vehicle, parkingSpot);
        return parkingTicket;
    }

    public boolean exitVehicle(ParkingTicket ticket,PaymentStrategy paymentStrategy) {
        PricingStrategy pricingStrategy = pricingStrategyFactory.getStrategy(ticket.getVehicle().getVehicleType());
        double amount=feeCalculater.calculateFee(ticket.getEntryTime(), LocalDateTime.now(), pricingStrategy);
        PaymentService ps = new PaymentService();
        ps.Payment(amount, paymentStrategy);
        ticket.getParkingSpot().removeVehicle();
        ticket.closeTicket(amount);
        return true;
    }
}

public class Main {
    public static void main(String[] args) {
        ParkingSpot spot1 = new ParkingSpot(SpotType.MOTORCYCLE);
        ParkingSpot spot2 = new ParkingSpot(SpotType.COMPACT);
        ParkingSpot spot3 = new ParkingSpot(SpotType.LARGE);
        ParkingSpot spot4 = new ParkingSpot(SpotType.LARGE);

        ParkingFloor floor1 = new ParkingFloor(1);
        floor1.addSpot(spot1);
        floor1.addSpot(spot2);

        ParkingFloor floor2 = new ParkingFloor(2);
        floor2.addSpot(spot3);
        floor2.addSpot(spot4);

        // 3. Create parking lot
        List<ParkingFloor> floors = new ArrayList<>();
        floors.add(floor1);
        floors.add(floor2);

        ParkingLot parkingLot = new ParkingLot(floors);

        // 4. Create allocation strategy
        // ParkingAllocationStrategy allocationStrategy =
        //         new BestFitAllocationStrategy();

        // 5. Create pricing strategy factory and fee calculator
        // PricingStrategyFactory pricingFactory =
        //         new PricingStrategyFactory();

        // ParkingFeeCalculator feeCalculator =
        //         new ParkingFeeCalculator(pricingFactory);

        // // 6. Create payment service
        // PaymentService paymentService = new PaymentService();

        // 7. Create facade
        ParkingFacade parkingFacade = new ParkingFacade(
                parkingLot
        );

        Vehicle car = new Vehicle("MH12AB1234", VehicleType.CAR);

        ParkingTicket ticket = parkingFacade.parkVehicle(car);

        if (ticket == null) {
            System.out.println("Parking Full!");
            return;
        }

        System.out.println("Vehicle parked successfully!");
        System.out.println("Spot Type: " + ticket.getParkingSpot().getSpotType());

        PaymentStrategy paymentStrategy = new UPiPayment();

        boolean success = parkingFacade.exitVehicle(ticket, paymentStrategy);

        if (success) {
            System.out.println("Payment successful!");
            System.out.println("Vehicle exited successfully!");
        } else {
            System.out.println("Payment failed!");
        }
    }
}