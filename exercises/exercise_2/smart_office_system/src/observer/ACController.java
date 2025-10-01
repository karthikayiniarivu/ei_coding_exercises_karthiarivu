package observer;

import core.Room;

public class ACController implements OccupancyObserver {

    @Override
    public void update(Room room) {
        if (room.isOccupied()) {
            System.out.println("AC turned ON for Room " + room.getRoomNumber());
        } else {
            System.out.println("AC turned OFF for Room " + room.getRoomNumber());
        }
    }
}
