// package ISP.Q1;

// interface SmartDevice {
//     void turnOn();
//     void turnOff();
//     void setTemperature(int temperature);
//     void setBrightness(int brightness);
//     void playMusic(String song);
// }

// class SmartLight implements SmartDevice {

//     private String name;
//     private boolean isOn;

//     SmartLight(String name) {
//         this.name = name;
//     }

//     public void turnOn() {
//         isOn = true;
//         System.out.println(name + " turned on");
//     }

//     public void turnOff() {
//         isOn = false;
//         System.out.println(name + " turned off");
//     }

//     public void setBrightness(int brightness) {
//         if (isOn) {
//             System.out.println("Brightness: " + brightness);
//         }
//     }

//     public void setTemperature(int temperature) {
//         throw new UnsupportedOperationException();
//     }

//     public void playMusic(String song) {
//         throw new UnsupportedOperationException();
//     }
// }

// class SmartHomeService {

//     public void turnOnDevice(SmartDevice device) {
//         device.turnOn();
//         System.out.println("Activity logged");
//     }

//     public void adjustBrightness(
//             SmartDevice device, int brightness) {
//         device.setBrightness(brightness);
//     }

//     public void adjustTemperature(
//             SmartDevice device, int temperature) {
//         device.setTemperature(temperature);
//     }

//     public void playMusic(SmartDevice device, String song) {
//         device.playMusic(song);
//     }
// }

// public class Main {
//     public static void main(String[] args) {
//         SmartDevice light = new SmartLight("Bedroom Light");

//         SmartHomeService service = new SmartHomeService();

//         service.turnOnDevice(light);
//         service.adjustBrightness(light, 80);

//         // Unsupported operation
//         service.adjustTemperature(light, 24);
//     }
// }

package ISP.Q1;
abstract class Device{
    private String name;
    void turnOn(Device d){
        System.out.println(this.name+"Turned ON");
    }
    void turnOff(){
        System.out.println("Turned OFF");
    }
}
abstract class TemperatureControl extends Device{
    int temperature;
    void setTemperature(int temperature){
        this.temperature=temperature;
    }
}
abstract class BrightnessControl extends Device{
    int brightness;
    void setBrightness(int brightness){
        this.brightness=brightness;
    }
}
abstract class MusicControl extends Device{
    String song;
    void playMusic(String song){
        this.song=song;
    }
}
abstract class SmartTV extends BrightnessControl{

}
class SmartHomeService{
    public void turnOnDevice(Device d){
        d.turnOn(d);
    }

}
public class Main {
    public static void main(String[] args) {
        SmartHomeService shm= new SmartHomeService();
        Device d 
        shm.turnOnDevice(d);
    }
}
