import java.util.Scanner;
import biryani.Biryani;
import java.util.logging.Logger;

public class Main {
    private static final Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        System.out.println("Welcome to the Biryani Factory!");
        while (running) {
            try {
                System.out.println("\nPlease select Biryani type:");
                System.out.println("1. Chicken");
                System.out.println("2. Veg");
                System.out.println("3. Mutton");
                System.out.println("4. Exit");
                System.out.print("Your choice: ");
                int choice = Integer.parseInt(scanner.nextLine());

                Biryani biryani = null;
                switch(choice) {
                    case 1: biryani = BiryaniFactory.createBiryani("chicken"); break;
                    case 2: biryani = BiryaniFactory.createBiryani("veg"); break;
                    case 3: biryani = BiryaniFactory.createBiryani("mutton"); break;
                    case 4: running = false; continue;
                    default:
                        System.out.println("Invalid choice! Please try again.");
                        continue;
                }
                biryani.serve();
                logger.info("Order served: " + biryani.getClass().getSimpleName());
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                logger.severe("Exception: " + e.getMessage());
            }
        }
        System.out.println("Thank you for visiting the Biryani Factory!");
        scanner.close();
    }
}