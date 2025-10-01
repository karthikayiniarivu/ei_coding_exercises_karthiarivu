import core.*;
import observer.*;
import commands.*;
import utils.*;
import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {
        Office office = Office.getInstance();

        // Add global observers
        ACController ac = new ACController();
        LightController lights = new LightController();

        // Configure office
        office.configureRooms(3);
        for (Room room : office.getAllRooms()) {
            room.addObserver(ac);
            room.addObserver(lights);
        }

        // Example operations
        Command configCapacity = new Command() {
            @Override
            public void execute() {
                office.getRoom(1).setMaxCapacity(10);
            }
        };
        configCapacity.execute();

        Command addOccupants = new AddOccupantCommand(1, 2);
        addOccupants.execute();

        Command blockRoom = new BlockRoomCommand(1, LocalTime.of(9,0), 60);
        blockRoom.execute();

        Command cancelBooking = new CancelBookingCommand(1);
        cancelBooking.execute();

        Command removeOccupants = new AddOccupantCommand(1, 0);
        removeOccupants.execute();
    }
}
