package devices;

public class SmartHomeController {
    private static SmartHomeController instance;

    private AC ac;
    private Light light;

    private SmartHomeController() {
        ac = new AC();
        light = new Light();
    }

    public static synchronized SmartHomeController getInstance() {
        if (instance == null) {
            instance = new SmartHomeController();
        }
        return instance;
    }

    public void morningRoutine() {
        light.turnOn();
        ac.turnOn();
        System.out.println("Morning routine activated ✅");
    }

    public void nightRoutine() {
        ac.turnOff();
        light.turnOff();
        System.out.println("Night routine activated 🌙");
    }
}
