import command.*;
import core.MusicPlayer;
import util.LoggerUtil;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        MusicPlayer player = new MusicPlayer();
        Scanner scanner = new Scanner(System.in);

        boolean running = true;
        while (running) {
            try {
                System.out.println("\n=== Music Player ===");
                System.out.println("1. Play");
                System.out.println("2. Pause");
                System.out.println("3. Next Track");
                System.out.println("4. Previous Track");
                System.out.println("5. Exit");
                System.out.print("Choose option: ");

                String choice = scanner.nextLine().trim();
                Command command = null;

                switch (choice) {
                    case "1":
                        command = new PlayCommand(player);
                        break;
                    case "2":
                        command = new PauseCommand(player);
                        break;
                    case "3":
                        command = new NextTrackCommand(player);
                        break;
                    case "4":
                        command = new PreviousTrackCommand(player);
                        break;
                    case "5":
                        running = false;
                        LoggerUtil.log("Exiting Music Player");
                        continue;
                    default:
                        System.out.println("Invalid option. Try again.");
                }

                if (command != null) {
                    command.execute();
                }

            } catch (Exception e) {
                LoggerUtil.error("Failed to execute command", e);
            }
        }

        scanner.close();
    }
}
