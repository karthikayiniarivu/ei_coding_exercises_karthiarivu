package devices;

public class BasicLight implements Light {

    @Override
    public void turnOn() {
        System.out.println("Basic Light turned ON 💡");
    }

    @Override
    public void turnOff() {
        System.out.println("Basic Light turned OFF 💡");
    }
}