import devices.SmartHomeController;

public class Main {
    public static void main(String[] args) {
        SmartHomeController home = SmartHomeController.getInstance();

        System.out.println("=== Morning Routine ===");
        home.morningRoutine();

        System.out.println("\n=== Night Routine ===");
        home.nightRoutine();
    }
}
