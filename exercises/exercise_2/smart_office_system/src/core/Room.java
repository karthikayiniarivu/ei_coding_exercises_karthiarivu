package core;

import observer.OccupancyObserver;
import java.time.LocalTime;
import java.util.*;

public class Room {
    private int roomNumber;
    private int maxCapacity = 10; // default
    private int currentOccupancy = 0;
    private boolean isOccupied = false;
    private boolean isBooked = false;
    private LocalTime bookingStart;
    private int bookingDuration; // in minutes
    private List<OccupancyObserver> observers = new ArrayList<>();

    public Room(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    public int getRoomNumber() { return roomNumber; }

    public void setMaxCapacity(int capacity) {
        if (capacity <= 0) {
            System.out.println("Invalid capacity. Please enter a valid positive number.");
            return;
        }
        this.maxCapacity = capacity;
        System.out.println("Room " + roomNumber + " maximum capacity set to " + maxCapacity);
    }

    public void addObserver(OccupancyObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(OccupancyObserver observer) {
        observers.remove(observer);
    }

    private void notifyObservers() {
        for (OccupancyObserver obs : observers) {
            obs.update(this);
        }
    }

    public void addOccupants(int count) {
        if (count < 0) {
            System.out.println("Occupant count cannot be negative.");
            return;
        }
        this.currentOccupancy = count;
        boolean prevOccupied = isOccupied;
        isOccupied = count >= 2;
        if (prevOccupied != isOccupied) {
            notifyObservers();
        }
        if (isOccupied) {
            System.out.println("Room " + roomNumber + " is now occupied by " + count + " persons, AC and lights turned on.");
        } else {
            System.out.println("Room " + roomNumber + " is now unoccupied, AC and lights turned off.");
            if (isBooked) {
                System.out.println("Booking for Room " + roomNumber + " released due to inactivity.");
                isBooked = false;
            }
        }
    }

    public boolean bookRoom(LocalTime start, int duration) {
        if (isBooked) return false;
        isBooked = true;
        bookingStart = start;
        bookingDuration = duration;
        return true;
    }

    public boolean cancelBooking() {
        if (!isBooked) return false;
        isBooked = false;
        return true;
    }

    public boolean isBooked() { return isBooked; }
    public boolean isOccupied() { return isOccupied; }
}
