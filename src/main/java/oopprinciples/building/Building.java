package oopprinciples.building;

public class Building {
    int squareMeters;
    int numberOfRooms;
    int numberOfTerraces;
    boolean hasAlarm;


    public Building(int squareMeters, int numberOfRooms, int numberOfTerraces, boolean hasAlarm) {
        this.squareMeters = squareMeters;
        this.numberOfRooms = numberOfRooms;
        this.numberOfTerraces = numberOfTerraces;
        this.hasAlarm = hasAlarm;
    }


    public Building() {
    }


    public void setSquareMeters(int squareMeters) {
        this.squareMeters = squareMeters;
    }

    public void setNumberOfRooms(int numberOfRooms) {
        this.numberOfRooms = numberOfRooms;
    }

    public void setNumberOfTerraces(int numberOfTerraces) {
        this.numberOfTerraces = numberOfTerraces;
    }

    public void setHasAlarm(boolean hasAlarm) {
        this.hasAlarm = hasAlarm;
    }


    public int getSquareMeters() {
        return squareMeters;
    }

    public int getNumberOfRooms() {
        return numberOfRooms;
    }

    public int getNumberOfTerraces() {
        return numberOfTerraces;
    }

    public boolean getHasAlarm() {  // променето за конзистентност
        return hasAlarm;
    }


    public String buildingProcessTime() {
        return "Building process time";
    }
}