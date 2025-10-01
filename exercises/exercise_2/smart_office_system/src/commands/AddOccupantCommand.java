package commands;

import core.Office;
import core.Room;

public class AddOccupantCommand implements Command {
    private int roomNumber;
    private int count;

    public AddOccupantCommand(int roomNumber, int count) {
        this.roomNumber = roomNumber;
        this.count = count;
    }

    @Override
    public void execute() {
        Room room = Office.getInstance().getRoom(roomNumber);
        if (room == null) {
            System.out.println("Room " + roomNumber + " does not exist.");
            return;
        }
        room.addOccupants(count);
    }
}
