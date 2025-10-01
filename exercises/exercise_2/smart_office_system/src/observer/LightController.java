package observer;

import core.Room;

public class LightController implements OccupancyObserver {

    @Override
    public void update(Room room) {
        if (room.isOccupied()) {
            System.out.println("Lights turned ON for Room " + room.getRoomNumber());
        } else {
            System.out.println("Lights turned OFF for Room " + room.getRoomNumber());
        }
    }
}
