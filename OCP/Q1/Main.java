// Practice Question 1 — SRP + OCP
// Difficulty: Easy to Medium
// Notification Management System
// An application currently sends notifications through email, SMS and push notifications.

// Design a system with the following requirements:
// - Store user ID, name, email and phone number.
// - Support email notifications.
// - Support SMS notifications.
// - Support push notifications.
// - Maintain a service that coordinates notification sending.
// - Maintain a separate notification history logger.
// New requirement
// After completing your implementation, add WhatsApp notifications without modifying the existing notification implementations or notification service.
// Expected output
// Email notification sent to sid@gmail.com
// Notification logged successfully

// SMS notification sent to 9876543210
// Notification logged successfully

// Push notification sent to Sid
// Notification logged successfully


// Constraints
// - Follow both SRP and OCP.
// - Use interfaces and runtime polymorphism where appropriate.
// - Use non-static methods.
// - Follow encapsulation.
// - Avoid unnecessary classes.
// - Avoid using if-else or switch inside the notification service to select notification types.
package OCP.Q1;

import java.util.ArrayList;
import java.util.List;
class User{
    private int UserID;
    private String Email;
    private String PhoneNumber;
    private String Name;
    User(int UserID,String Email,String Name,String PhoneNumber){
        this.UserID=UserID;
        this.Email=Email;
        this.PhoneNumber=PhoneNumber;
        this.Name= Name;
    }
    public int getUserID(){
        return UserID;
    }
}
interface Notification{
    void SendNotification(User u);
}
class EmailNotification implements Notification{
    public void SendNotification(User u){
        System.out.println("email notification send to user :"+ u.getUserID());
    }
}
class SMSNotification implements Notification{
    public void SendNotification(User u){
        System.out.println("SMS notification send to user :"+ u.getUserID());
    }
}
class PushNotification implements Notification{
    public void SendNotification(User u){
        System.out.println("Push notification send to user :"+ u.getUserID());
    }
}

class WhatsAppNotification implements Notification {
    @Override
    public void SendNotification(User u) {
        System.out.println(
            "WhatsApp notification sent to user: "
            + u.getUserID()
        );
    }
}

class Logger{
    public void NotificationLogger(){
        System.out.println("Notification logged successfully");
    }
}
// class NotificationService{
//     EmailNotification e;
//     SMSNotification s;
//     PushNotification p;
//     Logger l;
//     NotificationService(EmailNotification e ,SMSNotification s ,PushNotification p,Logger l){
//         this.e=e;
//         this.s = s;
//         this.p=p;
//         this.l=l;
//     }
//     public void NotifyUser(User u){
//         e.SendNotification(u);
//         l.NotificationLogger();
//         s.SendNotification(u);
//         l.NotificationLogger();
//         p.SendNotification(u);
//         l.NotificationLogger();
//     }
// } befor i was doing this  which was incorrect tas io would need to modift th class for adding new service
class NotificationService{
    Logger l;
    List<Notification>services= new ArrayList<>();
    NotificationService(Logger l){
        this.l=l;
    }
    public void addService(Notification n){
        services.add(n);
    }
    public void NotifyUser(User u){
        for (Notification notification : services) {
            notification.SendNotification(u);
            l.NotificationLogger();
        }
    }
}

public class Main {
    public static void main(String[] args) {
    EmailNotification e= new EmailNotification();
    SMSNotification s=new SMSNotification();
    PushNotification p=new PushNotification();

    Logger l = new Logger();
        NotificationService ns = new NotificationService(l);
        ns.addService(p);
        ns.addService(s);
        ns.addService(e);
        ns.addService(new WhatsAppNotification());
        User u = new User(10, "sid@gmail.com", "Sid", "9822006095");
        ns.NotifyUser(u);
    }
}
