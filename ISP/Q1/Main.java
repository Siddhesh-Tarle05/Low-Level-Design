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

// Common state and behavior
abstract class Device {
    private final String name;
    private boolean isOn;

    Device(String name) {
        this.name = name;
        this.isOn = false;
    }

    public void turnOn() {
        isOn = true;
        System.out.println(name + " turned ON");
    }

    public void turnOff() {
        isOn = false;
        System.out.println(name + " turned OFF");
    }

    public boolean isPoweredOn() {
        return isOn;
    }
}

// Capability interfaces
interface TemperatureControl {
    boolean setTemperature(int temperature);
}

interface BrightnessControl {
    boolean setBrightness(int brightness);
}

interface MusicControl {
    boolean playMusic(String song);
}

// Smart Light
class SmartLight extends Device implements BrightnessControl {
    private int brightness;

    SmartLight(String name) {
        super(name);
    }

    @Override
    public boolean setBrightness(int brightness) {
        if (!isPoweredOn()) {
            System.out.println("Device is OFF");
            return false;
        }

        if (brightness < 0 || brightness > 100) {
            System.out.println("Invalid brightness");
            return false;
        }

        this.brightness = brightness;
        System.out.println("Brightness set to " + brightness);
        return true;
    }
}

// Smart AC
class SmartAC extends Device implements TemperatureControl {
    private int temperature;

    SmartAC(String name) {
        super(name);
    }

    @Override
    public boolean setTemperature(int temperature) {
        if (!isPoweredOn()) {
            System.out.println("Device is OFF");
            return false;
        }

        if (temperature < 16 || temperature > 30) {
            System.out.println("Invalid temperature");
            return false;
        }

        this.temperature = temperature;
        System.out.println("Temperature set to " + temperature);
        return true;
    }
}

// Smart Speaker
class SmartSpeaker extends Device implements MusicControl {
    private String song;

    SmartSpeaker(String name) {
        super(name);
    }

    @Override
    public boolean playMusic(String song) {
        if (!isPoweredOn()) {
            System.out.println("Device is OFF");
            return false;
        }

        this.song = song;
        System.out.println("Playing music: " + song);
        return true;
    }
}

// Smart TV
class SmartTV extends Device
        implements BrightnessControl, MusicControl {

    private int brightness;
    private String song;

    SmartTV(String name) {
        super(name);
    }

    @Override
    public boolean setBrightness(int brightness) {
        if (!isPoweredOn()) {
            System.out.println("Device is OFF");
            return false;
        }

        if (brightness < 0 || brightness > 100) {
            System.out.println("Invalid brightness");
            return false;
        }

        this.brightness = brightness;
        System.out.println("Brightness set to " + brightness);
        return true;
    }

    @Override
    public boolean playMusic(String song) {
        if (!isPoweredOn()) {
            System.out.println("Device is OFF");
            return false;
        }

        this.song = song;
        System.out.println("Playing music: " + song);
        return true;
    }
}

// Separate logging responsibility
class ActivityLogger {
    public void log(String message) {
        System.out.println("Activity logged: " + message);
    }
}

// Coordinates device operations
class SmartHomeService {
    private final ActivityLogger logger;

    SmartHomeService(ActivityLogger logger) {
        this.logger = logger;
    }

    public void turnOnDevice(Device d) {
        d.turnOn();
        logger.log("Device turned ON");
    }

    public void turnOffDevice(Device d) {
        d.turnOff();
        logger.log("Device turned OFF");
    }

    public void adjustBrightness(
            BrightnessControl device, int brightness) {

        if (device.setBrightness(brightness)) {
            logger.log("Brightness adjusted");
        }
    }

    public void adjustTemperature(
            TemperatureControl device, int temperature) {

        if (device.setTemperature(temperature)) {
            logger.log("Temperature adjusted");
        }
    }

    public void playMusic(MusicControl device, String song) {
        if (device.playMusic(song)) {
            logger.log("Music started");
        }
    }
}

public class Main {
    public static void main(String[] args) {

        ActivityLogger logger = new ActivityLogger();
        SmartHomeService service = new SmartHomeService(logger);

        SmartLight light = new SmartLight("Bedroom Light");
        SmartAC ac = new SmartAC("Bedroom AC");
        SmartSpeaker speaker = new SmartSpeaker("Speaker");
        SmartTV tv = new SmartTV("Samsung TV");

        // Smart Light
        service.turnOnDevice(light);
        service.adjustBrightness(light, 80);

        // Smart AC
        service.turnOnDevice(ac);
        service.adjustTemperature(ac, 24);

        // Smart Speaker
        service.turnOnDevice(speaker);
        service.playMusic(speaker, "Believer");

        // Smart TV
        service.turnOnDevice(tv);
        service.adjustBrightness(tv, 70);
        service.playMusic(tv, "Perfect");

        // Test operation while switched off
        service.turnOffDevice(tv);
        service.adjustBrightness(tv, 50);

        // Invalid capability: compile-time error
        // service.adjustTemperature(tv, 24);
    }
}