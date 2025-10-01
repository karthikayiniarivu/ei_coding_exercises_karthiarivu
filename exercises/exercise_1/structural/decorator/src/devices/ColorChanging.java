package devices;

public class ColorChanging extends LightDecorator {

    public ColorChanging(Light light) {
        super(light);
    }

    @Override
    public void turnOn() {
        super.turnOn();
        System.out.println("Color changing feature enabled 🌈");
    }
}