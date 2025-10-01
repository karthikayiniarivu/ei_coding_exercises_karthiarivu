package commands;

import core.Office;
import core.Room;
import java.time.LocalTime;

public class BlockRoomCommand implements Command {
    private int roomNumber;
    private LocalTime start;
    private int duration;

    public BlockRoomCommand(int roomNumber, LocalTime start, int duration) {
        this.roomNumber = roomNumber;
        this.start = start;
        this.duration = duration;
    }

    @Override
    public void execute() {
        Room room = Office.getInstance().getRoom(roomNumber);
        if (room == null) {
            System.out.println("Room " + roomNumber + " does not exist.");
            return;
        }
        if (!room.bookRoom(start, duration)) {
            System.out.println("Room " + roomNumber + " is already booked during this time. Cannot book.");
        } else {
            System.out.println("Room " + roomNumber + " booked from " + start + " for " + duration + " minutes.");
        }
    }
}
