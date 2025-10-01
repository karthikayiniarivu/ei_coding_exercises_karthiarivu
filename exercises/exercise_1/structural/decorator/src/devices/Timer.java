package devices;

public class Timer extends LightDecorator {

    public Timer(Light light) {
        super(light);
    }

    @Override
    public void turnOn() {
        super.turnOn();
        System.out.println("Timer set: auto-off in 1 hour ⏰");
    }
}