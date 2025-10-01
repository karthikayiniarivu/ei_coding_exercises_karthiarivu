package commands;

import core.Office;
import core.Room;

public class CancelBookingCommand implements Command {
    private int roomNumber;

    public CancelBookingCommand(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    @Override
    public void execute() {
        Room room = Office.getInstance().getRoom(roomNumber);
        if (room == null) {
            System.out.println("Room " + roomNumber + " does not exist.");
            return;
        }
        if (!room.cancelBooking()) {
            System.out.println("Room " + roomNumber + " is not booked. Cannot cancel booking.");
        } else {
            System.out.println("Booking for Room " + roomNumber + " cancelled successfully.");
        }
    }
}
