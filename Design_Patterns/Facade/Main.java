package Design_Patterns.Facade;

// Subsystem 1
class SeatService {

    public boolean checkAvailability(String seatNumber) {
        System.out.println("Checking availability: " + seatNumber);
        return true;
    }

    public void reserveSeat(String seatNumber) {
        System.out.println("Seat reserved: " + seatNumber);
    }

    public void releaseSeat(String seatNumber) {
        System.out.println("Seat released: " + seatNumber);
    }
}

// Subsystem 2
class PaymentService {

    public boolean processPayment(double amount) {
        System.out.println("Payment successful: Rs. " + amount);
        return true;
    }
}

// Subsystem 3
class TicketService {

    public void generateTicket(String movieName, String seatNumber) {
        System.out.println("Ticket generated");
        System.out.println("Movie: " + movieName);
        System.out.println("Seat: " + seatNumber);
    }
}

// Subsystem 4
class NotificationService {

    public void sendConfirmation(String email) {
        System.out.println("Booking confirmation sent to: " + email);
    }
}

// Facade
class BookingFacade {

    private final SeatService seatService;
    private final PaymentService paymentService;
    private final TicketService ticketService;
    private final NotificationService notificationService;

    BookingFacade(
            SeatService seatService,
            PaymentService paymentService,
            TicketService ticketService,
            NotificationService notificationService) {

        this.seatService = seatService;
        this.paymentService = paymentService;
        this.ticketService = ticketService;
        this.notificationService = notificationService;
    }

    public void bookTicket(String movieName, String seatNumber,
                           double amount, String email) {

        if (!seatService.checkAvailability(seatNumber)) {
            System.out.println("Seat unavailable");
            return;
        }

        seatService.reserveSeat(seatNumber);

        if (!paymentService.processPayment(amount)) {
            seatService.releaseSeat(seatNumber);
            System.out.println("Booking failed");
            return;
        }

        ticketService.generateTicket(movieName, seatNumber);

        notificationService.sendConfirmation(email);

        System.out.println("Booking completed successfully");
    }
}

// Client
public class Main {

    public static void main(String[] args) {

        BookingFacade facade = new BookingFacade(
            new SeatService(),
            new PaymentService(),
            new TicketService(),
            new NotificationService()
        );

        facade.bookTicket(
            "Interstellar",
            "A10",
            350,
            "sid@gmail.com"
        );
    }
}