package core;

import java.util.*;

public class Office {
    private static Office instance;
    private Map<Integer, Room> rooms = new HashMap<>();

    private Office() {}

    public static synchronized Office getInstance() {
        if (instance == null) {
            instance = new Office();
        }
        return instance;
    }

    public void configureRooms(int count) {
        rooms.clear();
        for (int i = 1; i <= count; i++) {
            rooms.put(i, new Room(i));
        }
        System.out.println("Office configured with " + count + " meeting rooms: " + rooms.keySet());
    }

    public Room getRoom(int roomNumber) {
        return rooms.get(roomNumber);
    }

    public Collection<Room> getAllRooms() {
        return rooms.values();
    }
}
