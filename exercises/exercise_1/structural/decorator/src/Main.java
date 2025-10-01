import devices.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Basic Light ===");
        Light basic = new BasicLight();
        basic.turnOn();
        basic.turnOff();

        System.out.println("\n=== Light with Dimmer ===");
        Light dimmed = new Dimmer(new BasicLight());
        dimmed.turnOn();
        dimmed.turnOff();

        System.out.println("\n=== Light with Color Changing & Timer ===");
        Light fancy = new Timer(new ColorChanging(new BasicLight()));
        fancy.turnOn();
        fancy.turnOff();
    }
}