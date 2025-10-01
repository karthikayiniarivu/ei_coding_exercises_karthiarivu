package devices;

public class Dimmer extends LightDecorator {

    public Dimmer(Light light) {
        super(light);
    }

    @Override
    public void turnOn() {
        super.turnOn();
        System.out.println("Dimmer activated: brightness adjustable 🌗");
    }
}