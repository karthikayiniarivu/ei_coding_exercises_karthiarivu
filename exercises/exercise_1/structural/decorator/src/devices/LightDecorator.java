package devices;

public abstract class LightDecorator implements Light {
    protected Light decoratedLight;

    public LightDecorator(Light light) {
        this.decoratedLight = light;
    }

    @Override
    public void turnOn() {
        decoratedLight.turnOn();
    }

    @Override
    public void turnOff() {
        decoratedLight.turnOff();
    }
}